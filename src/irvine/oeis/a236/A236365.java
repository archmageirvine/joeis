package irvine.oeis.a236;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A236365 Primes whose binary and octal representation are also prime when read in decimal.
 * @author Gregory Morse
 */
public class A236365 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A236365() {
    super(1, p -> new Z(p.toString(2)).isProbablePrime() && new Z(p.toString(8)).isProbablePrime());
  }
}
