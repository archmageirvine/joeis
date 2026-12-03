package irvine.oeis.a400;

import irvine.oeis.CompositionSpanSequence;

/**
 * A400071 Number of compositions (ordered partitions) of n such that (greatest part) - (least part) &gt;= 2.
 * @author Gregory Morse
 */
public class A400071 extends CompositionSpanSequence {

  /** Construct the sequence. */
  public A400071() {
    super(1, true);
  }
}
