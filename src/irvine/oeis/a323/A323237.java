package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.a291.A291756;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323237 Lexicographically earliest sequence such that for all i, j, a(i) = a(j) =&gt; f(i) = f(j), where f(n) = A291756(n) for all n, except f(1) = -1 and for odd numbers n &gt; 1, f(n) = 0.
 * @author Gregory Morse
 */
public class A323237 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323237() {
    super(1, new SimpleTransformSequence(1, new A291756(), (n, v) -> n == 1 ? Z.NEG_ONE : (n & 1) == 1 ? Z.ZERO : v));
  }
}
