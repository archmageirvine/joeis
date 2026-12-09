package irvine.oeis.a300;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A300409 Number of centered triangular numbers dividing n.
 * @author Sean A. Irvine
 */
public class A300409 extends GfSequence {

  /** Construct the sequence. */
  public A300409() {
    super(1, Series.createSum("x^(3*k*(k+1)/2+1)/(1 - x^(3*k*(k+1)/2+1))", 0));
  }
}
