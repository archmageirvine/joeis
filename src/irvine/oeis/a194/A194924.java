package irvine.oeis.a194;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A194924 The number of set partitions of {1,2,...,n} into exactly two subsets A,B such that the greatest common divisor of |A| and |B| = 1.
 * @author Gregory Morse
 */
public class A194924 extends LambdaSequence {

  /** Construct the sequence. */
  public A194924() {
    super(2, n ->
      Z.valueOf(n).equals(Z.TWO) ? Z.ONE : Integers.SINGLETON.sum(1, new Q(n, 2).floor().longValueExact(),
        k -> Functions.GCD.z(Z.valueOf(k), Z.valueOf(n)
        .subtract(k)).equals(Z.ONE) ? Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)) : Z.ZERO));
  }
}
