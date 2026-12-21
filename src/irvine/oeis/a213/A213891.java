package irvine.oeis.a213;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;

/**
 * A213891 Fixed points of the sequence A262212 defined by the minimum number of 2's in the relation n*[n,2,2,...,2,n] = [x,...,x] between simple continued fractions.
 * @author Gregory Morse
 */
public class A213891 extends FilterSequence {

  /** Construct the sequence. */
  public A213891() {
    super(1, new A000027().skip(), n -> FibonacciRecurrenceDivisibility.firstPositiveZero(2, n).equals(n
            .add(1)));
  }
}
