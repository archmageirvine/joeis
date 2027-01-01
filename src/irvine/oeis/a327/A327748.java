package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A327748 Primes p such that the sum of p and the prime before p is not a multiple of 3.
 * @author Gregory Morse
 */
public class A327748 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A327748() {
    super(1, p -> p.isOdd() && p.add(Functions.PREV_PRIME.z(p)).mod(3) != 0);
  }
}
