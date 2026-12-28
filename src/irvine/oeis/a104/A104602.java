package irvine.oeis.a104;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A104602 Number of square (0,1)-matrices with exactly n entries equal to 1 and no zero row or columns.
 * @author Sean A. Irvine
 */
public class A104602 extends GfSequence {

  /** Construct the sequence. */
  public A104602() {
    super(0, Series.createSum("((1+x)^k - 1)^k / (1+x)^(k*(k+1))", 0));
  }
}
