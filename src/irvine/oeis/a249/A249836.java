package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.a088.A088306;

/**
 * A249836 Numbers n for which tan(n) &gt; n.
 * @author Gregory Morse
 */
public class A249836 extends A088306 {

  @Override
  public Z next() {
    Z n;
    do {
      n = super.next();
    } while (n.signum() < 0);
    return n;
  }
}
