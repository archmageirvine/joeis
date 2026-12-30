package irvine.oeis.a284;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A284257 a(n) = number of prime factors of n that are &lt; the square of smallest prime factor of n (counted with multiplicity), a(1) = 0.
 * @author Gregory Morse
 */
public class A284257 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A284257() {
    super(1, new A284255(), t -> Functions.BIG_OMEGA.z(t));
  }
}
