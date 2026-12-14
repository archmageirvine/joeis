package irvine.oeis.a382;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A382645 Number of king permutations on n elements not beginning with the smallest element and not ending with the largest element.
 * @author Sean A. Irvine
 */
public class A382645 extends GfSequence {

  /** Construct the sequence. */
  public A382645() {
    super(0, SQ.add(SQ.divide(SQ.x(), SQ.onePlusXToTheN(1)), Series.createSum("k!*x^k*(1-x)^k/(1+x)^(k+2)", 0)));
  }
}

