package irvine.oeis.a341;

import irvine.oeis.Sequence;
import irvine.oeis.a005.A005408;
import irvine.oeis.base.InducedBinaryWordSequence;

/**
 * A341256 Concatenation of all 01-words in the order induced by A004526; see Comments.
 * @author Gregory Morse
 */
public class A341256 extends InducedBinaryWordSequence {

  /** Construct the sequence. */
  public A341256() {
    super(new A005408());
  }

  /**
   * Enumerate the words, preserving leading zeroes.
   * @return the encoded words
   */
  public static Sequence words() {
    return words(new A005408());
  }
}
