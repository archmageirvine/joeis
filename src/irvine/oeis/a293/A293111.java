package irvine.oeis.a293;

import irvine.oeis.LambdaSequence;

/**
 * A293111 Number of multisets of nonempty words with a total of 2n letters over n-ary alphabet containing the n-th letter such that within each prefix of a word every letter of the alphabet is at least as frequent as the subsequent alphabet letter.
 * @author Gregory Morse
 */
public class A293111 extends LambdaSequence {

  private A293111(final A293109 table) {
    super(0, n -> table.a(2 * n, n));
  }

  /** Construct the sequence. */
  public A293111() {
    this(new A293109());
  }
}
