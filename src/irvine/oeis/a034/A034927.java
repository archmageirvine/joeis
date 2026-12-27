package irvine.oeis.a034;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A034927 Number of letters in "What is the next number in this sequence?".
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A034927 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param sum whether to sum the alphabet positions instead
   */
  protected A034927(final boolean sum) {
    super(1, FINITE, new Z[0]);
    for (final String word : "what is the next number in this sequence".split(" ")) {
      add(Z.valueOf(sum ? word.chars().map(c -> c - 'a' + 1).sum() : word.length()));
    }
  }

  /** Construct the sequence. */
  public A034927() {
    this(false);
  }
}
