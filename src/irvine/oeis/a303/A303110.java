package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A303110 Number of partitions of n into two parts (p,q), with p &lt; q, such that neither p+q nor |q-p| is semiprime.
 * @author Gregory Morse
 */
public class A303110 extends LambdaSequence {

  /** Construct the sequence. */
  public A303110() {
    super(1, n ->
      Integers.SINGLETON.sum(1, new Q(Z.valueOf(n).subtract(1), 2).floor().longValueExact(), i -> Z.ONE
        .subtract(Functions.BIG_OMEGA.z(Z.valueOf(n).subtract(Z.TWO
        .multiply(i))).equals(Z.TWO) ? Z.ONE : Z.ZERO).multiply(Z.ONE
        .subtract(Functions.BIG_OMEGA.z(Z.valueOf(n)).equals(Z.TWO) ? Z.ONE : Z.ZERO))));
  }
}
