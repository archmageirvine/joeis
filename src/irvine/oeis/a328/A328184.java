package irvine.oeis.a328;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328184 Denominator of time taken for a vertex of a rolling regular n-sided polygon to reach the ground.
 * @author Gregory Morse
 */
public class A328184 extends LambdaSequence {

  /** Construct the sequence. */
  public A328184() {
    super(3, n ->
      new Q(Z.valueOf(n).subtract(1).multiply(2).subtract(Z.valueOf(n).mod(Z.TWO)), Z.FOUR
        .multiply(n)).den());
  }
}
