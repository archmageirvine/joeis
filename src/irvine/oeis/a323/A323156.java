package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323156 Lexicographically earliest sequence such that for all i, j, a(i) = a(j) =&gt; f(i) = f(j), where f(n) = A323155(n) for all n, except f(1) = 0.
 * @author Gregory Morse
 */
public class A323156 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323156() {
    super(1, new SimpleTransformSequence(1, new A323155(), (n, v) -> n == 1 ? Z.ZERO : v));
  }
}
