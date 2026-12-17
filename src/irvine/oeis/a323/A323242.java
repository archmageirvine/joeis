package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.a300.A300226;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323242 Lexicographically earliest sequence such that a(i) = a(j) =&gt; f(i) = f(j) for all i, j, where f(n&lt;=2) = -n, f(n) = 0 if n is an even number &gt; 2, and f(n) = A300226(n) for odd numbers &gt;= 3.
 * @author Gregory Morse
 */
public class A323242 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323242() {
    super(1, new SimpleTransformSequence(1, new A300226(), (n, v) -> n <= 2 ? Z.valueOf(-n) : (n & 1) == 0 ? Z.ZERO : v));
  }
}
