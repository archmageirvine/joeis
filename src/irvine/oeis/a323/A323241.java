package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.a300.A300226;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323241 Lexicographically earliest sequence such that a(i) = a(j) =&gt; f(i) = f(j) for all i, j, where f(n&lt;=2) = -n, f(n) = 0 if n is an odd number &gt; 1, and f(n) = A300226(n) for even numbers &gt;= 4.
 * @author Gregory Morse
 */
public class A323241 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323241() {
    super(1, new SimpleTransformSequence(1, new A300226(), (n, v) -> n <= 2 ? Z.valueOf(-n) : (n & 1) == 1 ? Z.ZERO : v));
  }
}
