package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.FerrersStatistics;
import irvine.oeis.LambdaSequence;

/**
 * A325184 Last part of the origin-to-boundary partition of the Young diagram of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A325184 extends LambdaSequence {

  /** Construct the sequence. */
  public A325184() {
    super(1, n -> Z.valueOf(FerrersStatistics.lastDistanceCount(FerrersStatistics.fromHeinz(n))));
  }
}
