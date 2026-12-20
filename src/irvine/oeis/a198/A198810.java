package irvine.oeis.a198;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A198810 Number of closed paths of length n whose steps are 9th roots of unity, U_9(n).
 * @author Sean A. Irvine
 */
public class A198810 extends EgfSequence {

  /** Construct the sequence. */
  public A198810() {
    super(0, SQ.pow(Series.createSum("x^(3*k)/k!^3", 0), 3));
  }
}
