package irvine.oeis.a213;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;

/**
 * A213896 Fixed points of a sequence h(n) defined by the minimum number of 7's in the relation n*[n,7,7,...,7,n] = [x,...,x] between simple continued fractions.
 * @author Gregory Morse
 */
public class A213896 extends FilterSequence {

  /** Construct the sequence. */
  public A213896() {
    super(1, new A000027().skip(), n -> FibonacciRecurrenceDivisibility.firstPositiveZero(7, n).equals(n
            .add(1)));
  }
}
