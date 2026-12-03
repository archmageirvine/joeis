package irvine.oeis.a400;

import irvine.oeis.CompositionSpanSequence;

/**
 * A400070 Number of compositions (ordered partitions) of n such that (greatest part) - (least part) &lt;= 3.
 * @author Gregory Morse
 */
public class A400070 extends CompositionSpanSequence {

  /** Construct the sequence. */
  public A400070() {
    super(3, false);
  }
}
