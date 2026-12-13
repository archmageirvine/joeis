package irvine.oeis.a227;

import irvine.math.z.QuadraticFibonacci;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A227397 Related to Pisano periods: Numbers k such that the period of Fibonacci numbers mod k equals k+2.
 * @author Gregory Morse
 */
public class A227397 extends FilterSequence {

  /** Construct the sequence. */
  public A227397() {
    super(1, new A000027(), n -> QuadraticFibonacci.period(1, n).equals(n.add(2)));
  }
}
