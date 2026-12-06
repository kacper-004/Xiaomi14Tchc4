#!/system/bin/sh
MODDIR=${0%/*}
until [ "$(getprop sys.boot_completed)" = 1 ]; do sleep 5; done
sleep 20
sh $MODDIR/chargectl.sh daemon >/dev/null 2>&1 &
