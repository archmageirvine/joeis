package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A173626 Primes p such that p-1 has no prime factors larger than sqrt(p).
 * @author Gregory Morse
 */
public class A173626 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A173626() {
    super(1, p -> Functions.GPF.z(p.subtract(1)).square().compareTo(p) < 0);
  }
}
