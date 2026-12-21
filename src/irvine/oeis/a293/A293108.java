package irvine.oeis.a293;

import irvine.oeis.a182.A182172;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A293108 Number A(n,k) of multisets of nonempty words with a total of n letters over k-ary alphabet such that within each prefix of a word every letter of the alphabet is at least as frequent as the subsequent alphabet letter; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A293108 extends EulerProductArray {

  private A293108(final A182172 words) {
    super(0, (k, j, r) -> words.matrixElement(Math.toIntExact(j), k));
  }

  /** Construct the sequence. */
  public A293108() {
    this(new A182172());
  }
}
