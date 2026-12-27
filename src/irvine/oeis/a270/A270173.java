package irvine.oeis.a270;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A270173 Smallest number k such that A270172(k) = n.
 * @author Gregory Morse
 */
public class A270173 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    // Each leading digit takes at most nine more steps to disappear.
    // Choose the smallest digit that leaves enough places for the remaining steps.
    int elapsed = 0;
    Z res = Z.ZERO;
    for (int places = (++mN + 8) / 9; places > 0; --places) {
      for (int d = elapsed == 0 ? 1 : 0; d < 10; ++d) {
        final int t = elapsed + Math.floorMod(-d - elapsed, 10);
        if (t <= mN && mN - t <= 9 * (places - 1)) {
          res = res.multiply(10).add(d);
          elapsed = t;
          break;
        }
      }
    }
    return res.multiply(10);
  }
}
