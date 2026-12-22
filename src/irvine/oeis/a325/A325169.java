package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.FerrersStatistics;
import irvine.oeis.FerrersStatistics.Mode;
import irvine.oeis.LambdaSequence;

/**
 * A325169 Origin-to-boundary graph-distance of the Young diagram of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A325169 extends LambdaSequence {

  /** Construct the sequence. */
  public A325169() {
    super(1, n -> Z.valueOf(FerrersStatistics.value(FerrersStatistics.fromHeinz(n), Mode.MINIMUM)));
  }
}
