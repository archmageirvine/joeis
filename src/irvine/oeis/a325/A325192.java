package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.FerrersStatistics;
import irvine.oeis.FerrersStatistics.Mode;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A325192 Regular triangle read by rows where T(n,k) is the number of integer partitions of n such that the difference between the length of the minimal square containing and the maximal square contained in the Young diagram is k.
 * @author Gregory Morse
 */
public class A325192 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    return FerrersStatistics.distribution(n, Mode.SQUARE_GAP);
  }

  /** Construct the sequence. */
  public A325192() {
    super();
  }
}
