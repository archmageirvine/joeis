package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a003.A003418;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A362994 a(n) = lcm(1, 2, ..., n+1) * Bernoulli(n, 1). Alternating row sums of A362995 and A363154.
 * @author Gregory Morse
 */
public class A362994 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A362994() {
    super(0, new A003418().skip(1), (n, v) -> n == 1 ? Z.ONE : Functions.BERNOULLI.q(n).multiply(v).toZ());
  }
}
