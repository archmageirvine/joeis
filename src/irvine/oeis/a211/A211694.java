package irvine.oeis.a211;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A211694 Number of partitions of [n] that contain no isolated singletons.
 * @author Gregory Morse
 */
public class A211694 extends LambdaSequence {

  /** Construct the sequence. */
  public A211694() {
    super(0, n ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Integers.SINGLETON.sum(1, new Q(n,
        2).floor().longValueExact(), j -> Functions.BELL.z(Z.valueOf(j).subtract(1))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(j).subtract(1), Z.valueOf(j).subtract(1)))));
  }
}
