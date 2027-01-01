package irvine.oeis.a236;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A236537 Primes whose binary and ternary representations are also prime when read in decimal.
 * @author Gregory Morse
 */
public class A236537 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A236537() {
    super(1, p -> new Z(p.toString(2)).isProbablePrime() && new Z(p.toString(3)).isProbablePrime());
  }
}
