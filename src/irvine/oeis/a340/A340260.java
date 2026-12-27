package irvine.oeis.a340;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A340260 T(n, k) = Sum_{j=1..k} [n mod j &lt;&gt; 1], where [] is the Iverson bracket. Table read by rows.
 * @author Gregory Morse
 */
public class A340260 extends LambdaTriangle {

  /** Construct the sequence. */
  public A340260() {
    super(1, 1, 1, (n, k) -> Integers.SINGLETON.sum(1, k, j -> n % j == 1 ? Z.ZERO : Z.ONE));
  }
}
