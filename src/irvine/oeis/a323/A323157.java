package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323157 Lexicographically earliest sequence such that for all i, j, a(i) = a(j) =&gt; f(i) = f(j), where f(n) = A000265(A323155(n)) for all n, except with f(1) = 0.
 * @author Gregory Morse
 */
public class A323157 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323157() {
    super(1, new SimpleTransformSequence(1, new A323155(), (n, t) -> n == 1 ? Z.ZERO : t.makeOdd()));
  }
}
