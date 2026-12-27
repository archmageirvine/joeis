package irvine.oeis.a175;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A175324 Those positive integers n where no divisors of n but 1 contain only distinct run-lengths (of runs both of 0's and of 1's) when written in binary. A175323(a(n)) = 1.
 * @author Gregory Morse
 */
public class A175324 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A175324() {
    super(1, 1, n -> DivisorDigitFunctions.distinctRuns(n).isOne());
  }
}
