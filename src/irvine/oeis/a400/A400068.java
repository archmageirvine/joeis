package irvine.oeis.a400;

import irvine.oeis.CompositionSpanSequence;

/**
 * A400068 Number of compositions (ordered partitions) of n such that (greatest part) - (least part) &lt;= 2.
 * @author Gregory Morse
 */
public class A400068 extends CompositionSpanSequence {

  /** Construct the sequence. */
  public A400068() {
    super(2, false);
  }
}
