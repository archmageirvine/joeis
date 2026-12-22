package irvine.oeis.a350;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A350471 The number of days elapsed since the Gregorian (proleptic) date Sunday, December 31, 1 BC on 1/1/n, where 1/1/n is the Gregorian date in the format month/day/year, the New Year's Day of the year n.
 * @author Gregory Morse
 */
public class A350471 extends LambdaSequence {

  /** Construct the sequence. */
  public A350471() {
    super(1, n ->
      Z.valueOf(n).subtract(1).multiply(365).add(1).add(new Q(Z.valueOf(n).subtract(1), 4).floor())
        .subtract(new Q(Z.valueOf(n).subtract(1), 100).floor()).add(new Q(Z.valueOf(n).subtract(1),
        400).floor()));
  }
}
