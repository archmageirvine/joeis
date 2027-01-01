package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323236 Lexicographically earliest sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(1) = 0, f(n) = -1 if n is an even number &gt;= 2, and f(n) = A323234(n) for odd numbers &gt;= 3.
 * @author Gregory Morse
 */
public class A323236 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323236() {
    super(1, new SimpleTransformSequence(1, new A323234(), (n, x) -> n == 1 ? Z.ZERO : (n & 1) == 0 ? Z.NEG_ONE : x));
  }
}
