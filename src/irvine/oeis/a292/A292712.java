package irvine.oeis.a292;

import irvine.oeis.a226.A226873;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A292712 Number A(n,k) of multisets of nonempty words with a total of n letters over k-ary alphabet such that within each word every letter of the alphabet is at least as frequent as the subsequent alphabet letter; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A292712 extends EulerProductArray {

  private A292712(final A226873 words) {
    super(0, (k, j, r) -> words.matrixElement(Math.toIntExact(j), (int) Math.min(j, k)));
  }

  /** Construct the sequence. */
  public A292712() {
    this(new A226873());
  }
}
