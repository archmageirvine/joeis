package irvine.oeis.a383;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A383101 Number of compositions of n such that any part 1 can be m different colors where m is the largest part of the composition.
 * @author Sean A. Irvine
 */
public class A383101 extends GfSequence {

  /** Construct the sequence. */
  public A383101() {
    super(0, SQ.add(SQ.one(), Series.createSum("x^k/((1 - k*x - (x^2 - x^k)/(1 - x)) * (1 - k*x - (x^2 - x^(k+1))/(1 - x)))", 1)));
  }
}

