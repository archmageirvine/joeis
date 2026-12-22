package irvine.oeis.a293;

import irvine.oeis.LambdaSequence;

/**
 * A293972 Number of sets of exactly ten nonempty words with a total of n letters over n-ary alphabet such that within each prefix of a word every letter of the alphabet is at least as frequent as the subsequent alphabet letter.
 * @author Gregory Morse
 */
public class A293972 extends LambdaSequence {

  /** Construct the sequence. */
  public A293972() {
    this(new A293815());
  }

  private A293972(final A293815 triangle) {
    super(29, n -> triangle.count(Math.toIntExact(n), 10));
  }
}
