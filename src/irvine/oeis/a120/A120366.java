package irvine.oeis.a120;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A120366 Primes p such that p-1 is not a multiple of 3, 4 or 5.
 * @author Gregory Morse
 */
public class A120366 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A120366() {
    super(1, p -> p.mod(3) != 1 && p.mod(4) != 1 && p.mod(5) != 1);
  }
}
