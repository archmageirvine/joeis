package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.FerrersStatistics;
import irvine.oeis.FerrersStatistics.Mode;
import irvine.oeis.LambdaSequence;

/**
 * A325195 Difference between the length of the minimal triangular partition containing and the maximal triangular partition contained in the Young diagram of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A325195 extends LambdaSequence {

  /** Construct the sequence. */
  public A325195() {
    super(1, n -> Z.valueOf(FerrersStatistics.value(FerrersStatistics.fromHeinz(n), Mode.STAIRCASE_GAP)));
  }
}
