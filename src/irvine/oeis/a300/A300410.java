package irvine.oeis.a300;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A300410 Number of centered square numbers dividing n.
 * @author Sean A. Irvine
 */
public class A300410 extends GfSequence {

  /** Construct the sequence. */
  public A300410() {
    super(1, Series.createSum("x^(2*k*(k+1)+1)/(1 - x^(2*k*(k+1)+1))", 0));
  }
}
