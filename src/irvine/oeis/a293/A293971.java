package irvine.oeis.a293;

import irvine.oeis.LambdaSequence;

/**
 * A293971 Number of sets of exactly nine nonempty words with a total of n letters over n-ary alphabet such that within each prefix of a word every letter of the alphabet is at least as frequent as the subsequent alphabet letter.
 * @author Gregory Morse
 */
public class A293971 extends LambdaSequence {

  /** Construct the sequence. */
  public A293971() {
    this(new A293815());
  }

  private A293971(final A293815 triangle) {
    super(25, n -> triangle.count(Math.toIntExact(n), 9));
  }
}
