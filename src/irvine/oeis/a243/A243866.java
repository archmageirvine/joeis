package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.triangle.RectangleBinaryPatterns;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A243866 Table T(n,k), n&gt;=1, k&gt;=1, read by antidiagonals: T(n,k) = number of equivalence classes of ways of placing one 1 X 1 tile in an n X k rectangle under all symmetry operations of the rectangle.
 * @author Gregory Morse
 */
public class A243866 extends UpperLeftTriangle {

  @Override
  public Z matrixElement(final int n, final int k) {
    return RectangleBinaryPatterns.count(n, k, 1);
  }

  /** Construct the sequence. */
  public A243866() {
    super(1);
  }
}
