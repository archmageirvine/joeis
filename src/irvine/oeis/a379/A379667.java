package irvine.oeis.a379;

import irvine.oeis.PartialSumSequence;

/**
 * A379667 Number of finite multisets of positive integers with sum + product = n.
 * @author Gregory Morse
 */
public class A379667 extends PartialSumSequence {

  /** Construct the sequence. */
  public A379667() {
    super(0, new A379669());
  }
}
