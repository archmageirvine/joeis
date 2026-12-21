package irvine.oeis.a335;

import irvine.math.z.Z;

/**
 * A335499 1st Lucas-Wythoff array (w(n,k)), by antidiagonals; see Comments.
 * @author Gregory Morse
 */
public class A335499 extends A335500 {

  @Override
  public Z matrixElement(final int n, final int k) {
    return k == 2 ? mGolden.a(mGolden.a(n)).add(n) : super.matrixElement(n, k == 1 ? 1 : k - 1);
  }

  /** Construct the sequence. */
  public A335499() {
    super();
  }
}
