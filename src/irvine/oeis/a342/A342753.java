package irvine.oeis.a342;

import irvine.oeis.Sequence;
import irvine.oeis.a001.A001651;
import irvine.oeis.base.InducedBinaryWordSequence;

/**
 * A342753 Concatenation of all 01-words, in the order induced by A001651; see Comments.
 * @author Gregory Morse
 */
public class A342753 extends InducedBinaryWordSequence {

  /** Construct the sequence. */
  public A342753() {
    super(new A001651());
  }

  /**
   * Enumerate the words, preserving leading zeroes.
   * @return the encoded words
   */
  public static Sequence words() {
    return words(new A001651());
  }
}
