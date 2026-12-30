package irvine.oeis.a238;

import irvine.math.function.Functions;
import irvine.oeis.a240.A240024;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A238862 Inverse permutation to A239965.
 * @author Gregory Morse
 */
public class A238862 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A238862() {
    super(1, new A240024(), t -> t.subtract(Functions.PRIME_PI.z(t)));
  }
}
