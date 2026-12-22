package irvine.oeis.a259;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A259574 Sum of numbers in the n-th antidiagonal of the reciprocity array of 0.
 * @author Gregory Morse
 */
public class A259574 extends LambdaSequence {

  /** Construct the sequence. */
  public A259574() {
    super(1, n ->
      Integers.SINGLETON.sum(1, n, m -> Integers.SINGLETON.sum(0, Z.valueOf(m)
        .subtract(1).longValueExact(), k -> new Q(Z.valueOf(n).multiply(k), m).floor())));
  }
}
