package irvine.oeis.a252;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A252765 Number of distinct n-colored necklaces with n beads per color.
 * @author Gregory Morse
 */
public class A252765 extends LambdaSequence {

  /** Construct the sequence. */
  public A252765() {
    super(0, A252765::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(n == 0
      ? new Q(Z.ONE)
      : DivisorAggregate.sumQ(Z.valueOf(n), d ->
      new Q(Functions.PHI.z(Z.valueOf(n)
      .divide(d).longValueExact())
      .multiply(Functions.FACTORIAL.z(Z.valueOf(n)
      .multiply(d).longValueExact())))
      .divide(new Q(Functions.FACTORIAL.z(d.longValueExact())
      .pow(n)
      .multiply(Z.valueOf(n)
      .square())))));
  }
}
