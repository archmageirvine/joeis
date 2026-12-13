package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A163332 Self-inverse permutation of the integers for constructing the Peano curve in an N X N grid.
 * @author Gregory Morse
 */
public class A163332 extends Sequence0 implements DirectSequence {

  private long mN = -1;

  @Override
  public Z a(final Z n) {
    final String digits = n.toString(9);
    final StringBuilder res = new StringBuilder(digits.length());
    boolean reflectX = false;
    boolean reflectY = false;
    for (int k = 0; k < digits.length(); ++k) {
      final int d = digits.charAt(k) - '0';
      final int x = reflectX ? 2 - d % 3 : d % 3;
      final int y = reflectY ? 2 - d / 3 : d / 3;
      // The middle strip reverses the traversal along the other axis.
      res.append(3 * y + (y == 1 ? 2 - x : x));
      reflectX ^= y == 1;
      reflectY ^= x == 1;
    }
    return new Z(res.toString(), 9);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
