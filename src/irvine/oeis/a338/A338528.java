package irvine.oeis.a338;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A338528 Number of partitions of k*n into two parts (s,t) such that s &lt;= t and t | k*s for k = 1..n.
 * @author Gregory Morse
 */
public class A338528 extends LambdaSequence {

  /** Construct the sequence. */
  public A338528() {
    super(1, n ->
      Integers.SINGLETON.sum(1, n, k -> Integers.SINGLETON.sum(1, new Q(Z.valueOf(n).multiply(k),
        2).floor().longValueExact(), i -> Z.ONE.subtract(new Q(Z.valueOf(k).multiply(i), Z.valueOf(k)
        .multiply(n).subtract(i)).ceiling()).add(new Q(Z.valueOf(k).multiply(i), Z.valueOf(k).multiply(n)
        .subtract(i)).floor()))));
  }
}
