package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.a291.A291750;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323238 Lexicographically earliest sequence such that for all i, j, a(i) = a(j) =&gt; f(i) = f(j), where f(n) = A291750(n) for all n, except for odd numbers n &gt; 1, f(n) = 0.
 * @author Gregory Morse
 */
public class A323238 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323238() {
    super(1, new SimpleTransformSequence(1, new A291750(), (n, v) -> n > 1 && (n & 1) == 1 ? Z.ZERO : v));
  }
}
