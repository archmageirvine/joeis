package irvine.oeis.a293;

import irvine.oeis.LambdaSequence;

/**
 * A293968 Number of sets of exactly six nonempty words with a total of n letters over n-ary alphabet such that within each prefix of a word every letter of the alphabet is at least as frequent as the subsequent alphabet letter.
 * @author Gregory Morse
 */
public class A293968 extends LambdaSequence {

  /** Construct the sequence. */
  public A293968() {
    this(new A293815());
  }

  private A293968(final A293815 triangle) {
    super(14, n -> triangle.count(Math.toIntExact(n), 6));
  }
}
