package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323235 Lexicographically earliest sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(1) = 0, f(n) = -1 if n is an odd number &gt; 1, and f(n) = A323234(n) for even numbers &gt;= 2.
 * @author Gregory Morse
 */
public class A323235 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323235() {
    super(1, new SimpleTransformSequence(1, new A323234(), (n, x) -> n == 1 ? Z.ZERO : (n & 1) == 1 ? Z.NEG_ONE : x));
  }
}
