package irvine.oeis.a330;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A330432 Number of permutations sigma of [n] such that k * sigma(k) &gt;= n for 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A330432 extends LambdaSequence {

  /** Construct the sequence. */
  public A330432() {
    super(0, n ->
      Integers.SINGLETON.product(1, n, k -> Z.valueOf(n).subtract(k).add(2).subtract(new Q(n,
        k).ceiling())));
  }
}
