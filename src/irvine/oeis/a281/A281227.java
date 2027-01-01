package irvine.oeis.a281;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A281227 Primes whose binary reflected Gray code representation is also the decimal representation of a prime.
 * @author Gregory Morse
 */
public class A281227 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A281227() {
    super(1, p -> new Z(p.xor(p.divide2()).toString(2)).isProbablePrime());
  }
}
