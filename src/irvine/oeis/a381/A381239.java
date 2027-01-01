package irvine.oeis.a381;

import irvine.oeis.FilterSequence;
import irvine.oeis.a191.A191610;

/**
 * A381239 Primes of the form Sum_{k &gt;= 0} floor(m/5^k) for some number m.
 * @author Gregory Morse
 */
public class A381239 extends FilterSequence {

  /** Construct the sequence. */
  public A381239() {
    super(1, new A191610(), PRIME);
  }
}
