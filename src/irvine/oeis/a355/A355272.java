package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A355272 Primes p for which p + q is not a multiple of 4, where q is the previous prime if p == 1 (mod 3) or else the next prime.
 * @author Gregory Morse
 */
public class A355272 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A355272() {
    super(1, p -> p.add(p.mod(3) == 1 ? Functions.PREV_PRIME.z(p) : Functions.NEXT_PRIME.z(p)).mod(4) != 0);
  }
}
