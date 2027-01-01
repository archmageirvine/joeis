package irvine.oeis.a135;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A135930 Primes whose integer square root is also prime.
 * @author Gregory Morse
 */
public class A135930 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A135930() {
    super(1, p -> Functions.SQRT.z(p).isProbablePrime());
  }
}
