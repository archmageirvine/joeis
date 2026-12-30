package irvine.oeis.a268;

import irvine.math.z.Z;

/**
 * A268133 If a(n) is not a square, then a(n+1) = a(n) + a(n-1), else a(n+1) is the smallest positive integer not occurring earlier.
 * @author Gregory Morse
 */
public class A268133 extends A268131 {

  @Override
  protected boolean useSum(final Z n) {
    return !n.isSquare();
  }
}
