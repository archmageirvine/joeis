package irvine.oeis.a396;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A396832 Number of permutations p of [n] such that k * p(k) &gt;= n-1 for 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A396832 extends LambdaSequence {

  /** Construct the sequence. */
  public A396832() {
    super(0, n ->
      Z.valueOf(n).equals(Z.ONE) ? Z.ONE : Integers.SINGLETON.product(1, n, k -> Z.valueOf(n)
        .subtract(k).add(2).subtract(new Q(Z.valueOf(n).subtract(1), k).ceiling())));
  }
}
