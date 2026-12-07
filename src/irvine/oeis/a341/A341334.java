package irvine.oeis.a341;

import irvine.oeis.Sequence;
import irvine.oeis.a016.A016777;
import irvine.oeis.base.InducedBinaryWordSequence;

/**
 * A341334 Concatenation of all 01-words, in the order induced by A016777; see Comments.
 * @author Gregory Morse
 */
public class A341334 extends InducedBinaryWordSequence {

  /** Construct the sequence. */
  public A341334() {
    super(new A016777());
  }

  /**
   * Enumerate the words, preserving leading zeroes.
   * @return the encoded words
   */
  public static Sequence words() {
    return words(new A016777());
  }
}
