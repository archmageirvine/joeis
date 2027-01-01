package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A355273 Primes p for which p + q is a multiple of 4, where q is the previous prime if p == 2 (mod 3) or the next prime otherwise.
 * @author Gregory Morse
 */
public class A355273 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A355273() {
    super(1, p -> p.isOdd() && p.add(p.mod(3) == 2 ? Functions.PREV_PRIME.z(p) : Functions.NEXT_PRIME.z(p)).mod(4) == 0);
  }
}
