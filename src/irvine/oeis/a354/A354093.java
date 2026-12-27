package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A354093 a(n) = sigma(A354091(n)), where A354091 is fully multiplicative prime shift which replaces the primes of the form 3k+2 by the next larger such prime, while other primes stay as they are, and sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A354093 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A354093() {
    super(1, new A354091(), Functions.SIGMA1::z);
  }
}
