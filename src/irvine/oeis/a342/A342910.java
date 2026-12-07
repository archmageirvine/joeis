package irvine.oeis.a342;

import irvine.oeis.Sequence;
import irvine.oeis.a032.A032766;
import irvine.oeis.base.InducedBinaryWordSequence;

/**
 * A342910 Concatenation of all 01-words, in the order induced by A032766; see Comments.
 * @author Gregory Morse
 */
public class A342910 extends InducedBinaryWordSequence {

  /** Construct the sequence. */
  public A342910() {
    super(new A032766().skip(1));
  }

  /**
   * Enumerate the words, preserving leading zeroes.
   * @return the encoded words
   */
  public static Sequence words() {
    return words(new A032766().skip(1));
  }
}
