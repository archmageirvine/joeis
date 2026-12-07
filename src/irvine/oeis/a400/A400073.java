package irvine.oeis.a400;

import irvine.oeis.CompositionSpanSequence;

/**
 * A400073 Number of compositions (ordered partitions) of n such that (greatest part) - (least part) &gt;= 3.
 * @author Gregory Morse
 */
public class A400073 extends CompositionSpanSequence {

  /** Construct the sequence. */
  public A400073() {
    super(2, true);
  }
}
