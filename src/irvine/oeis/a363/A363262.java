package irvine.oeis.a363;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A363262 Number of integer compositions of n in which the greatest part appears more than once.
 * @author Gregory Morse
 */
public class A363262 extends GfSequence {

  /** Construct the sequence. */
  public A363262() {
    super(1, Series.createSum("x^(2*k)*(1-x)^3/((1-2*x+x^k)^2*(1-2*x+x^(k+1)))", 1, k -> k / 2));
  }
}
