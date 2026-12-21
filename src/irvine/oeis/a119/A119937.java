package irvine.oeis.a119;

import irvine.math.z.Z;
import irvine.oeis.a003.A003418;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A119937 Triangle of numbers related to the spectrum of the hydrogen (H) atom.
 * @author Gregory Morse
 */
public class A119937 extends LambdaTriangle {

  private static final A003418 LCM = new A003418();

  static Z scaled(final long m, final long n) {
    final Z lcm = LCM.a(m);
    return lcm.divide(n).square().subtract(lcm.divide(m).square());
  }

  /** Construct the sequence. */
  public A119937() {
    super(2, 2, 1, (m, n) -> scaled(m, n));
  }
}
