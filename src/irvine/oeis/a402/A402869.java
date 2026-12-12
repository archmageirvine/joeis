package irvine.oeis.a402;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a064.A064421;

/**
 * A402869 allocated for Alex Ratushnyak.
 * @author Sean A. Irvine
 */
public class A402869 extends PartialSumSequence {

  /** Construct the sequence. */
  public A402869() {
    super(1, new DifferenceSequence(1, new A064421(), true).prepend(1));
  }
}
