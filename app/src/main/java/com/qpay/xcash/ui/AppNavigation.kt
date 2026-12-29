package com.qpay.xcash.ui

import android.net.Uri
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import com.qpay.xcash.ui.theme.AppTheme
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.qpay.xcash.ui.cards.add.AddNewCardScreen
import com.qpay.xcash.ui.cashin.CashInScreen
import com.qpay.xcash.ui.cashin.CashInViewModel
import com.qpay.xcash.ui.cashin.paymentmethod.PaymentMethodScreen
import com.qpay.xcash.ui.cashin.result.CashInResultScreen
import com.qpay.xcash.ui.cards.detail.CardDetailScreen
import com.qpay.xcash.ui.cards.linked_success.LinkedSuccessScreen
import com.qpay.xcash.ui.cards.select.SelectCardTypeScreen
import com.qpay.xcash.ui.avatar.CameraScreen
import com.qpay.xcash.ui.avatar.EditAvatarScreen
import com.qpay.xcash.ui.friend.FriendScreen
import com.qpay.xcash.ui.friend.FriendViewModel
import com.qpay.xcash.ui.friend.addFriend.AddFriendScreen
import com.qpay.xcash.ui.friend.detail.FriendDetailScreen
import com.qpay.xcash.ui.friend.detail.FriendDetailViewModel
import com.qpay.xcash.ui.friend.emptylist.EmptyListScreen
import com.qpay.xcash.ui.friend.list.FriendListScreen
import com.qpay.xcash.ui.friend.list.FriendListViewModel
import com.qpay.xcash.ui.friend.qrcode.QRCodeScreen
import com.qpay.xcash.ui.components.QrMode
import com.qpay.xcash.ui.home.notifications.NotificationsScreen
import com.qpay.xcash.ui.home.notifications.NotificationsViewModel
import com.qpay.xcash.ui.home.transaction_detail.TransactionDetailScreen
import com.qpay.xcash.ui.home.transaction_detail.TransactionDetailViewModel
import com.qpay.xcash.ui.home.update_log.UpdateLogScreen
import com.qpay.xcash.ui.home.update_log.UpdateLogViewModel
import com.qpay.xcash.ui.login.LoginScreen
import com.qpay.xcash.ui.login.LoginViewModel
import com.qpay.xcash.ui.membercenter.MemberCenterScreen
import com.qpay.xcash.ui.store.StoreScreen
import com.qpay.xcash.ui.store.pointhistory.PointHistoryScreen
import com.qpay.xcash.ui.rewards.RewardsScreen
import com.qpay.xcash.ui.rewards.RewardsViewModel
import com.qpay.xcash.ui.rewards.history.RewardsHistoryScreen
import com.qpay.xcash.ui.main.MainScreen
import com.qpay.xcash.ui.home.setting.SettingScreen
import com.qpay.xcash.ui.profile.edit.ProfileEditScreen
import com.qpay.xcash.ui.profile.security.SecurityCenterScreen
import com.qpay.xcash.ui.profile.transaction.TransactionHistoryScreen
import com.qpay.xcash.ui.profile.verification.VerificationStatusScreen
import com.qpay.xcash.ui.scanpay.ScanPayViewModel
import com.qpay.xcash.ui.scanpay.confirm.ConfirmPaymentScreen
import com.qpay.xcash.ui.scanpay.input.InputAmountScreen
import com.qpay.xcash.ui.scanpay.success.TransactionSuccessfulScreen
import com.qpay.xcash.ui.transfer.GeneralTransferScreen
import com.qpay.xcash.ui.transfer.GeneralTransferViewModel
import com.qpay.xcash.ui.transfer.wallet.WalletTransferScreen
import com.qpay.xcash.ui.transfer.wallet.WalletTransferViewModel
import com.qpay.xcash.ui.transfer.confirm.ConfirmTransferScreen
import com.qpay.xcash.ui.transfer.result.TransferResultScreen
import com.qpay.xcash.ui.transfer.transferChannel.TransferChannelScreen
import com.qpay.xcash.ui.welcome.WelcomeScreen
import com.qpay.xcash.ui.welcome.WelcomeViewModel

@Composable
fun AppNavigation(
    appViewModel: AppViewModel = hiltViewModel()
) {
    val navController = rememberNavController()
    val currentTheme by appViewModel.currentTheme.collectAsState()

    LaunchedEffect(Unit) {
        appViewModel.logoutEvent.collect {
            if (navController.currentDestination?.route != Routes.LOGIN) {
                navController.navigate(Routes.LOGIN) {
                    popUpTo(0) { inclusive = true }
                }
            }
        }
    }

    AppTheme(colors = currentTheme.colors, assets = currentTheme.assets) {
        NavHost(navController = navController, startDestination = Routes.WELCOME) {

            composable(Routes.WELCOME) {
                val welcomeViewModel: WelcomeViewModel = hiltViewModel()
                WelcomeScreen(
                    viewModel = welcomeViewModel,
                    onNavigateToHome = {
                        navController.navigate(Routes.mainAtTab(0)) {
                            popUpTo(Routes.WELCOME) { inclusive = true }
                        }
                    },
                    onNavigateToLogin = {
                        navController.navigate(Routes.LOGIN) {
                            popUpTo(Routes.WELCOME) { inclusive = true }
                        }
                    }
                )
            }

            composable(Routes.LOGIN) {
                val loginViewModel: LoginViewModel = hiltViewModel()
                LoginScreen(
                    viewModel = loginViewModel,
                    onNavigateToHome = {
                        navController.navigate(Routes.mainAtTab(0)) {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    }
                )
            }

            composable(
                route = Routes.MAIN,
                arguments = listOf(navArgument("tab") { type = NavType.IntType; defaultValue = 0 }),
                exitTransition = {
                    when (targetState.destination.route) {
                        Routes.PROFILE_EDIT -> slideOutHorizontally { -it }
                        Routes.SECURITY_CENTER -> slideOutHorizontally { -it }
                        Routes.TRANSACTION_HISTORY -> slideOutHorizontally { -it }
                        Routes.VERIFICATION_STATUS -> slideOutHorizontally { -it }
                        Routes.SELECT_CARD_TYPE -> slideOutHorizontally { -it }
                        Routes.CARD_DETAIL -> slideOutHorizontally { -it }
                        Routes.SCAN_PAY_INPUT_AMOUNT -> slideOutHorizontally { -it }
                        Routes.SETTINGS -> slideOutHorizontally { -it }
                        Routes.CARD_LINKED_SUCCESS -> slideOutHorizontally { -it }
                        Routes.TRANSACTION_DETAIL -> slideOutHorizontally { -it }
                        Routes.UPDATE_LOG -> slideOutHorizontally { -it }
                        Routes.NOTIFICATIONS -> slideOutHorizontally { -it }
                        Routes.EDIT_AVATAR -> slideOutHorizontally { -it }
                        Routes.CAMERA -> slideOutHorizontally { -it }
                        Routes.FRIEND -> slideOutHorizontally { -it }
                        Routes.CASH_IN -> slideOutHorizontally { -it }
                        Routes.PAYMENT_METHOD -> slideOutHorizontally { -it }
                        Routes.CASH_IN_RESULT -> slideOutHorizontally { -it }
                        Routes.GENERAL_TRANSFER -> slideOutHorizontally { -it }
                        Routes.WALLET_TRANSFER -> slideOutHorizontally { -it }
                        Routes.MEMBER_CENTER -> slideOutHorizontally { -it }
                        Routes.STORE -> slideOutHorizontally { -it }
                        Routes.REWARDS -> slideOutHorizontally { -it }
                        else -> null
                    }
                },
                popEnterTransition = {
                    when (initialState.destination.route) {
                        Routes.PROFILE_EDIT -> slideInHorizontally { -it }
                        Routes.SECURITY_CENTER -> slideInHorizontally { -it }
                        Routes.TRANSACTION_HISTORY -> slideInHorizontally { -it }
                        Routes.VERIFICATION_STATUS -> slideInHorizontally { -it }
                        Routes.SELECT_CARD_TYPE -> slideInHorizontally { -it }
                        Routes.CARD_DETAIL -> slideInHorizontally { -it }
                        Routes.SCAN_PAY_INPUT_AMOUNT -> slideInHorizontally { -it }
                        Routes.SETTINGS -> slideInHorizontally { -it }
                        Routes.CARD_LINKED_SUCCESS -> slideInHorizontally { -it }
                        Routes.TRANSACTION_DETAIL -> slideInHorizontally { -it }
                        Routes.UPDATE_LOG -> slideInHorizontally { -it }
                        Routes.NOTIFICATIONS -> slideInHorizontally { -it }
                        Routes.EDIT_AVATAR -> slideInHorizontally { -it }
                        Routes.CAMERA -> slideInHorizontally { -it }
                        Routes.FRIEND -> slideInHorizontally { -it }
                        Routes.CASH_IN -> slideInHorizontally { -it }
                        Routes.PAYMENT_METHOD -> slideInHorizontally { -it }
                        Routes.CASH_IN_RESULT -> slideInHorizontally { -it }
                        Routes.GENERAL_TRANSFER -> slideInHorizontally { -it }
                        Routes.WALLET_TRANSFER -> slideInHorizontally { -it }
                        Routes.MEMBER_CENTER -> slideInHorizontally { -it }
                        Routes.STORE -> slideInHorizontally { -it }
                        Routes.REWARDS -> slideInHorizontally { -it }
                        else -> null
                    }
                }
            ) { backStackEntry ->
                val scanPayViewModel = hiltViewModel<ScanPayViewModel>(backStackEntry)
                val initialTab = backStackEntry.arguments?.getInt("tab") ?: 0
                MainScreen(
                    scanPayViewModel = scanPayViewModel,
                    initialTab = initialTab,
                    onNavigate = { navController.navigate(it) }
                )
            }

            // ── Profile sub-pages ──────────────────────────────────────────────
            composable(
                route = Routes.PROFILE_EDIT,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } }
            ) {
                ProfileEditScreen(onBack = { navController.popBackStack() })
            }

            composable(
                route = Routes.SECURITY_CENTER,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } }
            ) {
                val viewModel =
                    hiltViewModel<com.qpay.xcash.ui.profile.security.SecurityCenterViewModel>()
                SecurityCenterScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                route = Routes.TRANSACTION_HISTORY,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } }
            ) {
                val viewModel =
                    hiltViewModel<com.qpay.xcash.ui.profile.transaction.TransactionHistoryViewModel>()
                TransactionHistoryScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                route = Routes.VERIFICATION_STATUS,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } }
            ) {
                val viewModel =
                    hiltViewModel<com.qpay.xcash.ui.profile.verification.VerificationStatusViewModel>()
                VerificationStatusScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                route = Routes.EDIT_AVATAR,
                arguments = listOf(navArgument("imageUri") { type = NavType.StringType; defaultValue = "" }),
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } }
            ) { backStackEntry ->
                val imageUriString = backStackEntry.arguments?.getString("imageUri") ?: ""
                EditAvatarScreen(
                    imageUri = Uri.parse(imageUriString),
                    onCancel = { navController.popBackStack() },
                    onChoose = { _, _ -> navController.popBackStack() }
                )
            }

            composable(
                route = Routes.CAMERA,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } }
            ) {
                CameraScreen(
                    onCancel = { navController.popBackStack() },
                    onPhotoCaptured = { uri ->
                        navController.popBackStack()
                        navController.navigate(Routes.editAvatar(uri.toString()))
                    }
                )
            }

            composable(
                route = Routes.FRIEND,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } },
                exitTransition = { slideOutHorizontally { -it } },
                popEnterTransition = { slideInHorizontally { -it } }
            ) {
                val viewModel = hiltViewModel<FriendViewModel>()
                FriendScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onNavigateFriendList = { navController.navigate(Routes.FRIEND_LIST) },
                    onNavigateEmptyList = { navController.navigate(Routes.EMPTY_LIST) },
                    onNavigateAddFriend = { navController.navigate(Routes.ADD_FRIEND) },
                    onNavigateQrCode = { mode -> navController.navigate(Routes.friendQrCode(mode.name)) }
                )
            }

            composable(
                route = Routes.EMPTY_LIST,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } },
                exitTransition = { slideOutHorizontally { -it } },
                popEnterTransition = { slideInHorizontally { -it } }
            ) {
                EmptyListScreen(
                    onBack = { navController.popBackStack() },
                    onAddFriend = { navController.navigate(Routes.ADD_FRIEND) }
                )
            }

            composable(
                route = Routes.FRIEND_LIST,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } },
                exitTransition = { slideOutHorizontally { -it } },
                popEnterTransition = { slideInHorizontally { -it } }
            ) {
                val viewModel = hiltViewModel<FriendListViewModel>()
                FriendListScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onNavigate = { navController.navigate(it) }
                )
            }

            composable(
                route = Routes.FRIEND_DETAIL,
                arguments = listOf(navArgument("friendId") { type = NavType.StringType }),
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } }
            ) {
                val viewModel = hiltViewModel<FriendDetailViewModel>()
                FriendDetailScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                route = Routes.ADD_FRIEND,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } },
                exitTransition = { slideOutHorizontally { -it } },
                popEnterTransition = { slideInHorizontally { -it } }
            ) {
                AddFriendScreen(onBack = { navController.popBackStack() })
            }

            composable(
                route = Routes.FRIEND_QR_CODE,
                arguments = listOf(navArgument("mode") { type = NavType.StringType; defaultValue = "SCAN_QR" }),
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } }
            ) { backStackEntry ->
                val modeArg = backStackEntry.arguments?.getString("mode") ?: "SCAN_QR"
                val initialMode = runCatching { QrMode.valueOf(modeArg) }.getOrDefault(QrMode.SCAN_QR)
                QRCodeScreen(
                    onBack = { navController.popBackStack() },
                    initialMode = initialMode
                )
            }

            // ── Home sub-pages ────────────────────────────────────────────────
            composable(
                route = Routes.SETTINGS,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } }
            ) {
                val viewModel =
                    hiltViewModel<com.qpay.xcash.ui.home.setting.SettingViewModel>()
                SettingScreen(
                    viewModel = viewModel,
                    currentTheme = currentTheme,
                    onThemeChange = { appViewModel.setTheme(it) },
                    onBack = { navController.popBackStack() },
                    onNavigate = { navController.navigate(it) }
                )
            }

            composable(
                route = Routes.MEMBER_CENTER,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } },
                exitTransition = { slideOutHorizontally { -it } },
                popEnterTransition = { slideInHorizontally { -it } }
            ) {
                MemberCenterScreen(
                    onBack = { navController.popBackStack() },
                    onNavigate = { navController.navigate(it) }
                )
            }

            composable(
                route = Routes.STORE,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } },
                exitTransition = { slideOutHorizontally { -it } },
                popEnterTransition = { slideInHorizontally { -it } }
            ) {
                StoreScreen(
                    onBack = { navController.popBackStack() },
                    onNavigate = { navController.navigate(it) }
                )
            }

            composable(
                route = Routes.POINT_HISTORY,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } }
            ) {
                PointHistoryScreen(onBack = { navController.popBackStack() })
            }

            // RewardsViewModel scope 到 REWARDS_FLOW，RewardsScreen 與 RewardsHistoryScreen 共用同一個 instance
            navigation(
                startDestination = Routes.REWARDS,
                route = Routes.REWARDS_FLOW
            ) {
                composable(
                    route = Routes.REWARDS,
                    enterTransition = { slideInHorizontally { it } },
                    popExitTransition = { slideOutHorizontally { it } },
                    exitTransition = { slideOutHorizontally { -it } },
                    popEnterTransition = { slideInHorizontally { -it } }
                ) { backStackEntry ->
                    val flowEntry = remember(backStackEntry) {
                        navController.getBackStackEntry(Routes.REWARDS_FLOW)
                    }
                    RewardsScreen(
                        viewModel = hiltViewModel<RewardsViewModel>(flowEntry),
                        onBack = { navController.popBackStack() },
                        onNavigate = { navController.navigate(it) }
                    )
                }

                composable(
                    route = Routes.REWARDS_HISTORY,
                    enterTransition = { slideInHorizontally { it } },
                    popExitTransition = { slideOutHorizontally { it } }
                ) { backStackEntry ->
                    val flowEntry = remember(backStackEntry) {
                        navController.getBackStackEntry(Routes.REWARDS_FLOW)
                    }
                    RewardsHistoryScreen(
                        rewardsViewModel = hiltViewModel<RewardsViewModel>(flowEntry),
                        onBack = { navController.popBackStack() }
                    )
                }
            }

            composable(
                route = Routes.UPDATE_LOG,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } }
            ) {
                val viewModel = hiltViewModel<UpdateLogViewModel>()
                UpdateLogScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                route = Routes.NOTIFICATIONS,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } }
            ) {
                val viewModel = hiltViewModel<NotificationsViewModel>()
                NotificationsScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onNavigate = { navController.navigate(it) }
                )
            }

            // ── CashIn sub-pages (CashInViewModel scoped to MAIN) ────────────
            composable(
                route = Routes.CASH_IN,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } },
                exitTransition = { slideOutHorizontally { -it } },
                popEnterTransition = { slideInHorizontally { -it } }
            ) { backStackEntry ->
                val mainEntry = remember(backStackEntry) {
                    navController.getBackStackEntry(Routes.MAIN)
                }
                val viewModel = hiltViewModel<CashInViewModel>(mainEntry)
                CashInScreen(
                    onBack = { navController.popBackStack() },
                    onNavigate = { navController.navigate(it) },
                    viewModel = viewModel
                )
            }

            composable(
                route = Routes.PAYMENT_METHOD,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } }
            ) { backStackEntry ->
                val mainEntry = remember(backStackEntry) {
                    navController.getBackStackEntry(Routes.MAIN)
                }
                val viewModel = hiltViewModel<CashInViewModel>(mainEntry)
                PaymentMethodScreen(
                    onBack = { navController.popBackStack() },
                    onNavigate = { navController.navigate(it) },
                    viewModel = viewModel
                )
            }

            composable(
                route = Routes.CASH_IN_RESULT,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } }
            ) { backStackEntry ->
                val mainEntry = remember(backStackEntry) {
                    navController.getBackStackEntry(Routes.MAIN)
                }
                val viewModel = hiltViewModel<CashInViewModel>(mainEntry)
                CashInResultScreen(
                    onConfirm = {
                        navController.navigate(Routes.mainAtTab(0)) {
                            popUpTo(Routes.MAIN) { inclusive = true }
                        }
                    },
                    onTransactionHistoryClick = { navController.navigate(Routes.TRANSACTION_HISTORY) },
                    viewModel = viewModel
                )
            }

            // ── Transfer sub-pages ────────────────────────────────────────────
            composable(
                route = Routes.GENERAL_TRANSFER,
                arguments = listOf(
                    navArgument("countryCode") { type = NavType.StringType; defaultValue = "" },
                    navArgument("phoneNumber") { type = NavType.StringType; defaultValue = "" }
                ),
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } },
                exitTransition = { slideOutHorizontally { -it } },
                popEnterTransition = { slideInHorizontally { -it } }
            ) {
                val viewModel = hiltViewModel<GeneralTransferViewModel>()
                GeneralTransferScreen(
                    onBack = { navController.popBackStack() },
                    onNext = { accountName, fee, accountNumber ->
                        navController.navigate(Routes.walletTransfer(accountName, fee, accountNumber))
                    },
                    viewModel = viewModel
                )
            }

            // WalletTransferViewModel scope 到 WALLET_TRANSFER_FLOW，WalletTransferScreen 與 ConfirmTransferScreen 共用同一個 instance
            navigation(
                startDestination = Routes.WALLET_TRANSFER,
                route = Routes.WALLET_TRANSFER_FLOW
            ) {
                composable(
                    route = Routes.WALLET_TRANSFER,
                    arguments = listOf(
                        navArgument("accountName") { type = NavType.StringType; defaultValue = "" },
                        navArgument("fee") { type = NavType.IntType; defaultValue = 0 },
                        navArgument("accountNumber") { type = NavType.StringType; defaultValue = "" },
                        navArgument("accountNumberLocked") { type = NavType.BoolType; defaultValue = false }
                    ),
                    enterTransition = { slideInHorizontally { it } },
                    popExitTransition = { slideOutHorizontally { it } },
                    exitTransition = { slideOutHorizontally { -it } },
                    popEnterTransition = { slideInHorizontally { -it } }
                ) { backStackEntry ->
                    val flowEntry = remember(backStackEntry) {
                        navController.getBackStackEntry(Routes.WALLET_TRANSFER_FLOW)
                    }
                    val viewModel = hiltViewModel<WalletTransferViewModel>(flowEntry)
                    WalletTransferScreen(
                        onBack = { navController.popBackStack() },
                        onNext = { navController.navigate(Routes.CONFIRM_TRANSFER) },
                        onSelectReceivingMethod = { navController.navigate(Routes.TRANSFER_CHANNEL) },
                        viewModel = viewModel
                    )
                }

                composable(
                    route = Routes.TRANSFER_CHANNEL,
                    enterTransition = { slideInHorizontally { it } },
                    popExitTransition = { slideOutHorizontally { it } }
                ) { backStackEntry ->
                    val flowEntry = remember(backStackEntry) {
                        navController.getBackStackEntry(Routes.WALLET_TRANSFER_FLOW)
                    }
                    val walletTransferViewModel = hiltViewModel<WalletTransferViewModel>(flowEntry)
                    TransferChannelScreen(
                        onBack = { navController.popBackStack() },
                        onNext = { channel ->
                            walletTransferViewModel.selectReceivingChannel(channel.name)
                            navController.popBackStack()
                        }
                    )
                }

                composable(
                    route = Routes.CONFIRM_TRANSFER,
                    enterTransition = { slideInHorizontally { it } },
                    popExitTransition = { slideOutHorizontally { it } },
                    exitTransition = { slideOutHorizontally { -it } },
                    popEnterTransition = { slideInHorizontally { -it } }
                ) { backStackEntry ->
                    val flowEntry = remember(backStackEntry) {
                        navController.getBackStackEntry(Routes.WALLET_TRANSFER_FLOW)
                    }
                    val viewModel = hiltViewModel<WalletTransferViewModel>(flowEntry)
                    ConfirmTransferScreen(
                        onBack = { navController.popBackStack() },
                        onNavigate = { navController.navigate(it) },
                        viewModel = viewModel
                    )
                }

                composable(
                    route = Routes.TRANSFER_RESULT,
                    enterTransition = { slideInHorizontally { it } },
                    popExitTransition = { slideOutHorizontally { it } },
                    exitTransition = { slideOutHorizontally { -it } },
                    popEnterTransition = { slideInHorizontally { -it } }
                ) { backStackEntry ->
                    val flowEntry = remember(backStackEntry) {
                        navController.getBackStackEntry(Routes.WALLET_TRANSFER_FLOW)
                    }
                    val viewModel = hiltViewModel<WalletTransferViewModel>(flowEntry)
                    TransferResultScreen(
                        onDone = {
                            navController.navigate(Routes.mainAtTab(0)) {
                                popUpTo(Routes.MAIN) { inclusive = true }
                            }
                        },
                        onTransactionHistoryClick = { navController.navigate(Routes.TRANSACTION_HISTORY) },
                        onAddFriendClick = { navController.navigate(Routes.ADD_FRIEND) },
                        // 失敗時：Try Again 回到 ConfirmTransferScreen 重新驗證送出；Reload Wallet 前往儲值
                        onTryAgainClick = { navController.popBackStack() },
                        onReloadWalletClick = { navController.navigate(Routes.CASH_IN) },
                        viewModel = viewModel
                    )
                }
            }

            // ── ScanPay sub-pages (ScanPayViewModel scoped to MAIN) ──────────
            composable(
                route = Routes.SCAN_PAY_INPUT_AMOUNT,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } },
                exitTransition = { slideOutHorizontally { -it } },
                popEnterTransition = { slideInHorizontally { -it } }
            ) { backStackEntry ->
                val mainEntry = remember(backStackEntry) {
                    navController.getBackStackEntry(Routes.MAIN)
                }
                val viewModel = hiltViewModel<ScanPayViewModel>(mainEntry)
                InputAmountScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onNavigate = { navController.navigate(it) }
                )
            }

            composable(
                route = Routes.SCAN_PAY_CONFIRM_PAYMENT,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } }
            ) { backStackEntry ->
                val mainEntry = remember(backStackEntry) {
                    navController.getBackStackEntry(Routes.MAIN)
                }
                val viewModel = hiltViewModel<ScanPayViewModel>(mainEntry)
                ConfirmPaymentScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onNavigate = { navController.navigate(it) }
                )
            }

            composable(
                route = Routes.SCAN_PAY_TRANSACTION_SUCCESSFUL,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } }
            ) { backStackEntry ->
                val mainEntry = remember(backStackEntry) {
                    navController.getBackStackEntry(Routes.MAIN)
                }
                val viewModel = hiltViewModel<ScanPayViewModel>(mainEntry)
                TransactionSuccessfulScreen(
                    viewModel = viewModel,
                    onBack = {
                        navController.navigate(Routes.mainAtTab(0)) {
                            popUpTo(Routes.MAIN) { inclusive = true }
                        }
                    }
                )
            }

            // ── Cards sub-pages ────────────────────────────────────────────────
            composable(
                route = Routes.SELECT_CARD_TYPE,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } },
                exitTransition = { slideOutHorizontally { -it } },
                popEnterTransition = { slideInHorizontally { -it } }
            ) {
                SelectCardTypeScreen(
                    onBack = { navController.popBackStack() },
                    onNavigate = { navController.navigate(it) }
                )
            }

            composable(
                route = Routes.ADD_NEW_CARD,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } },
                exitTransition = { slideOutHorizontally { -it } }
            ) {
                AddNewCardScreen(
                    onBack = { navController.popBackStack() },
                    onNavigate = { navController.navigate(it) }
                )
            }

            composable(
                route = Routes.CARD_LINKED_SUCCESS,
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } }
            ) {
                // 若這個新增卡片流程是從 PaymentMethod 進來的（PAYMENT_METHOD 仍留在 back stack 上），
                // 完成後就跳回 PaymentMethod，而不是重置到 Home/Cards tab
                fun returnToPaymentMethodIfPresent(): Boolean {
                    return try {
                        navController.getBackStackEntry(Routes.PAYMENT_METHOD)
                        navController.popBackStack(Routes.PAYMENT_METHOD, false)
                    } catch (e: IllegalArgumentException) {
                        false
                    }
                }
                LinkedSuccessScreen(
                    onSetupPrimary = {
                        if (!returnToPaymentMethodIfPresent()) {
                            navController.navigate(Routes.mainAtTab(0)) {
                                popUpTo(Routes.MAIN) { inclusive = true }
                            }
                        }
                    },
                    onNotNow = {
                        if (!returnToPaymentMethodIfPresent()) {
                            navController.navigate(Routes.mainAtTab(1)) {
                                popUpTo(Routes.MAIN) { inclusive = true }
                            }
                        }
                    }
                )
            }

            composable(
                route = Routes.CARD_DETAIL,
                arguments = listOf(navArgument("cardId") { type = NavType.IntType }),
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } }
            ) {
                CardDetailScreen(onBack = { navController.popBackStack() })
            }

            composable(
                route = Routes.TRANSACTION_DETAIL,
                arguments = listOf(navArgument("orderId") { type = NavType.StringType }),
                enterTransition = { slideInHorizontally { it } },
                popExitTransition = { slideOutHorizontally { it } }
            ) {
                val viewModel = hiltViewModel<TransactionDetailViewModel>()
                TransactionDetailScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }

        }
    } // AppTheme
}
