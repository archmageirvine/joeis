package irvine.oeis.a158;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A158473 Primes whose digit sum contains one or more digits of the same prime.
 * @author Gregory Morse
 */
public class A158473 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A158473() {
    super(1, p -> {
      final String s = p.toString();
      return Functions.DIGIT_SUM.z(p).toString().chars().anyMatch(c -> s.indexOf(c) >= 0);
    });
  }
}
