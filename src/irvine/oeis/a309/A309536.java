package irvine.oeis.a309;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A309536 Total number of triangular numbers in all compositions of n.
 * @author Sean A. Irvine
 */
public class A309536 extends GfSequence {

  /** Construct the sequence. */
  public A309536() {
    super(0, Series.createSum("x^(k*(k+1)/2)*(1-x)^2/(1-2*x)^2", 1));
  }
}
