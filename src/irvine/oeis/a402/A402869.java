package irvine.oeis.a402;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a064.A064421;

/**
 * A402869 Distance to travel to n through all smaller integers, 1,2,...,n-1, in the ECG sequence (A064413): a(1)=1, a(n) = a(n-1) + abs(A064421(n)-A064421(n-1)).
 * @author Sean A. Irvine
 */
public class A402869 extends PartialSumSequence {

  /** Construct the sequence. */
  public A402869() {
    super(1, new DifferenceSequence(1, new A064421(), true).prepend(1));
  }
}
