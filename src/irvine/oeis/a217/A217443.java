package irvine.oeis.a217;

import irvine.oeis.a000.A000040;
import irvine.oeis.prime.ConsecutivePrimeSumFilter;

/**
 * A217443 Primes p such that p^2 is an arithmetic average of 4 consecutive primes.
 * @author Gregory Morse
 */
public class A217443 extends ConsecutivePrimeSumFilter {

  /** Construct the sequence. */
  public A217443() {
    super(new A000040(), 4, p -> p.square().multiply(4));
  }
}
