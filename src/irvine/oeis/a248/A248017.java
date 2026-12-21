package irvine.oeis.a248;

import irvine.math.z.Z;
import irvine.oeis.triangle.RectangleBinaryPatterns;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A248017 Table T(n,k), n&gt;=1, k&gt;=1, read by antidiagonals: T(n,k) = number of equivalence classes of ways of placing five 1 X 1 tiles in an n X k rectangle under all symmetry operations of the rectangle.
 * @author Gregory Morse
 */
public class A248017 extends UpperLeftTriangle {

  @Override
  public Z matrixElement(final int n, final int k) {
    return RectangleBinaryPatterns.count(n, k, 5);
  }

  /** Construct the sequence. */
  public A248017() {
    super(1);
  }
}
