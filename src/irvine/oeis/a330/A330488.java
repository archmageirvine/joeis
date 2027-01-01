package irvine.oeis.a330;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A330488 Primes p such that p+2 is prime and p+A001414(p+1)+(p+2) is prime.
 * @author Gregory Morse
 */
public class A330488 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A330488() {
    super(1, p -> p.add(2).isProbablePrime() && p.add(p.add(2)).add(Functions.SOPFR.z(p.add(1))).isProbablePrime());
  }
}
