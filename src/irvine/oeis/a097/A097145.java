package irvine.oeis.a097;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A097145 Total sum of minimum list sizes in all sets of lists of n-set, cf. A000262.
 * @author Sean A. Irvine
 */
public class A097145 extends EgfSequence {

  /** Construct the sequence. */
  public A097145() {
    super(0, Series.createSum("exp(x^k/(1-x))-1", 1));
  }
}
