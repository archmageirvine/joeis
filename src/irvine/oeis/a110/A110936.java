package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.oeis.a166.A166062;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A110936 a(n) = denominator(Bernoulli(prime(n) - 1))/prime(n).
 * @author Gregory Morse
 */
public class A110936 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A110936() {
    super(1, new A166062(), (n, v) -> v.divide(Functions.PRIME.z(n)));
  }
}
