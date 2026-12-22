package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A303113 Number of partitions of n into two distinct positive integers (s,t), s &lt; t, such that t is semiprime and |t-s| is not semiprime.
 * @author Gregory Morse
 */
public class A303113 extends LambdaSequence {

  /** Construct the sequence. */
  public A303113() {
    super(1, n ->
      Integers.SINGLETON.sum(1, new Q(Z.valueOf(n).subtract(1), 2).floor().longValueExact(),
        i -> (Functions.BIG_OMEGA.z(Z.valueOf(n).subtract(i)).equals(Z.TWO) ? Z.ONE : Z.ZERO)
        .multiply(Z.ONE.subtract(Functions.BIG_OMEGA.z(Z.valueOf(n).subtract(Z.TWO
        .multiply(i))).equals(Z.TWO) ? Z.ONE : Z.ZERO))));
  }
}
