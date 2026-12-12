package irvine.oeis.a091;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A091567 Primes p such that p^2-p-1 is prime.
 * @author Gregory Morse
 */
public class A091567 extends FilterSequence {

  /** Construct the sequence. */
  public A091567() {
    super(1, new A000040(), k -> k.square().subtract(k).subtract(1).isPrime());
  }
}
