package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.FerrersStatistics;
import irvine.oeis.FerrersStatistics.Mode;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A325189 Regular triangle read by rows where T(n,k) is the number of integer partitions of n with maximum origin-to-boundary graph-distance equal to k.
 * @author Gregory Morse
 */
public class A325189 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    return FerrersStatistics.distribution(n, Mode.MAXIMUM);
  }

  /** Construct the sequence. */
  public A325189() {
    super();
  }
}
