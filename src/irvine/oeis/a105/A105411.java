package irvine.oeis.a105;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A105411 Primes p = prime(k) such that both p+2 and prime(k+4)-2 are prime numbers.
 * @author Gregory Morse
 */
public class A105411 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A105411() {
    super(1, new A105410(), v -> Functions.PRIME.z(v.subtract(1)));
  }
}
