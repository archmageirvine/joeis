package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.FerrersStatistics;
import irvine.oeis.FerrersStatistics.Mode;
import irvine.oeis.LambdaSequence;

/**
 * A325178 Difference between the length of the minimal square containing and the maximal square contained in the Young diagram of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A325178 extends LambdaSequence {

  /** Construct the sequence. */
  public A325178() {
    super(1, n -> Z.valueOf(FerrersStatistics.value(FerrersStatistics.fromHeinz(n), Mode.SQUARE_GAP)));
  }
}
