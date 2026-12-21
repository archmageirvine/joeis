package irvine.oeis.a213;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;

/**
 * A213898 Fixed points of a sequence h(n) defined by the minimum number of 9's in the relation n*[n,9,9,...,9,n] = [x,...,x] between simple continued fractions.
 * @author Gregory Morse
 */
public class A213898 extends FilterSequence {

  /** Construct the sequence. */
  public A213898() {
    super(1, new A000027().skip(), n -> FibonacciRecurrenceDivisibility.firstPositiveZero(9, n).equals(n
            .add(1)));
  }
}
