package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A354094 a(n) = phi(A354091(n)), where A354091 is fully multiplicative prime shift which replaces the primes of the form 3k+2 by the next larger such prime, while other primes stay as they are, and phi is Euler totient function.
 * @author Gregory Morse
 */
public class A354094 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A354094() {
    super(1, new A354091(), Functions.PHI::z);
  }
}
