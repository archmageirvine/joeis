package irvine.oeis.a133;

import irvine.math.function.Functions;
import irvine.oeis.a113.A113709;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A133555 Order of A113709(n) among composite positive integers.
 * @author Gregory Morse
 */
public class A133555 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A133555() {
    super(2, new A113709(), v -> v.subtract(Functions.PRIME_PI.z(v)).subtract(1));
  }
}
