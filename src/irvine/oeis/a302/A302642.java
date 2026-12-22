package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A302642 Number of partitions of n into two parts such that the positive difference of the parts is semiprime.
 * @author Gregory Morse
 */
public class A302642 extends LambdaSequence {

  /** Construct the sequence. */
  public A302642() {
    super(1, n ->
      Integers.SINGLETON.sum(1, new Q(Z.valueOf(n).subtract(1), 2).floor().longValueExact(),
        i -> Functions.BIG_OMEGA.z(Z.valueOf(n).subtract(Z.TWO
        .multiply(i))).equals(Z.TWO) ? Z.ONE : Z.ZERO));
  }
}
