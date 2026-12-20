package irvine.oeis.a060;

import irvine.math.z.Z;

/**
 * A060624 Number d-dimensional tilings of the unary zonotope Z(D,d). Here the codimension D-d is equal to 5 and d varies.
 * @author Georg Fischer
 */
public class A060624 extends A060596 {

  private int mN = -1;

  /** Construct the sequence. */
  public A060624() {
    setOffset(0);
  }

  @Override
  public Z next() {
    ++mN;
    return count(mN + 1, mN + 5);
  }
}
