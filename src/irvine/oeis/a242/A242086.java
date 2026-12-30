package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A242086 Triangle read by rows: T(n,k) is the number of compositions of n into odd parts with first part k.
 * @author Gregory Morse
 */
public class A242086 extends BaseTriangle {

  @Override
  public Z triangleElement(final int n, final int k) {
    return n == 0 || (n == k && (k & 1) != 0) ? Z.ONE : (k & 1) == 0 ? Z.ZERO : Functions.FIBONACCI.z(n - k);
  }
}
