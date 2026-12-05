package irvine.oeis.a099;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A099823 G.f. is the continued fraction: A(x) = 1/[1 - x/[1 - (x-x^2)/[1 - (x^2-x^4)/[1 - (x^3-x^6)/[1-... - (x^n-x^(2n))/[1 - ... ]]]]]]].
 * @author Sean A. Irvine
 */
public class A099823 extends GfSequence {

  /** Construct the sequence. */
  public A099823() {
    super(0, SQ.inverse(SQ.subtract(SQ.one(), SQ.shift(Series.createSum("(-1)^k*(x^((3*k+2)*k) + x^((3*k+1)*(k+1)))", 0), 1))));
  }
}

