package irvine.oeis.a113;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.English;

/**
 * A113172 Scrabble value of English word for the number n.
 * @author Gregory Morse
 */
public class A113172 extends LambdaSequence {

  private static final int[] SCORES = {1, 3, 3, 2, 1, 4, 2, 4, 1, 8, 5, 1, 3, 1, 1, 3, 10, 1, 1, 1, 1, 4, 4, 8, 4, 10};

  /** Construct the sequence. */
  public A113172() {
    super(0, n -> Z.valueOf(English.SINGLETON.toRawText(Math.toIntExact(n)).chars().map(c -> SCORES[c - 'a']).sum()));
  }
}
