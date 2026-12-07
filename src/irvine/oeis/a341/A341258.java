package irvine.oeis.a341;

import irvine.oeis.Sequence;
import irvine.oeis.a000.A000201;
import irvine.oeis.base.InducedBinaryWordSequence;

/**
 * A341258 Concatenation of all 01-words, in the order induced by A000201; see Comments.
 * @author Gregory Morse
 */
public class A341258 extends InducedBinaryWordSequence {

  /** Construct the sequence. */
  public A341258() {
    super(new A000201());
  }

  /**
   * Enumerate the words, preserving leading zeroes.
   * @return the encoded words
   */
  public static Sequence words() {
    return words(new A000201());
  }
}
