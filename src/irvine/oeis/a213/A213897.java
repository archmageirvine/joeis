package irvine.oeis.a213;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;

/**
 * A213897 Fixed points of a sequence h(n) defined by the minimum number of 8's in the relation n*[n,8,8,...,8,n] = [x,...,x] between simple continued fractions.
 * @author Gregory Morse
 */
public class A213897 extends FilterSequence {

  /** Construct the sequence. */
  public A213897() {
    super(1, new A000027().skip(), n -> FibonacciRecurrenceDivisibility.firstPositiveZero(8, n).equals(n
            .add(1)));
  }
}
