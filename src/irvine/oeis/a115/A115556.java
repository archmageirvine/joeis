package irvine.oeis.a115;

import irvine.oeis.base.ConcatenatedProductSequence;

/**
 * A115556 Numbers whose square is the concatenation of two numbers 9*m and m.
 * @author Georg Fischer
 */
public class A115556 extends ConcatenatedProductSequence {

  /** Construct the sequence. */
  public A115556() {
    super(1, "pm", 9, 1, 0);
  }
}
