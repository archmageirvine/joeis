package irvine.oeis.a293;

import irvine.oeis.LambdaSequence;

/**
 * A293964 Number of sets of exactly two nonempty words with a total of n letters over n-ary alphabet such that within each prefix of a word every letter of the alphabet is at least as frequent as the subsequent alphabet letter.
 * @author Gregory Morse
 */
public class A293964 extends LambdaSequence {

  /** Construct the sequence. */
  public A293964() {
    this(new A293815());
  }

  private A293964(final A293815 triangle) {
    super(3, n -> triangle.count(Math.toIntExact(n), 2));
  }
}
