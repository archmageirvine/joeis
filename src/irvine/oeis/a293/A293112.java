package irvine.oeis.a293;

import irvine.math.z.Z;
import irvine.oeis.a182.A182172;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A293112 Number A(n,k) of sets of nonempty words with a total of n letters over k-ary alphabet such that within each prefix of a word every letter of the alphabet is at least as frequent as the subsequent alphabet letter; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A293112 extends EulerProductArray {

  private A293112(final A182172 words) {
    super(0, (k, j, r) -> {
      final Z count = words.matrixElement(Math.toIntExact(j), k);
      return (r & 1) == 1 ? count : count.negate();
    });
  }

  /** Construct the sequence. */
  public A293112() {
    this(new A182172());
  }
}
