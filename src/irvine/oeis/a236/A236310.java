package irvine.oeis.a236;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A236310 Expansion of Sum_{k&gt;=0} x^((k+1)^2)/(1-x)^k.
 * @author Sean A. Irvine
 */
public class A236310 extends GfSequence {

  /** Construct the sequence. */
  public A236310() {
    super(0, Series.createSum("x^((k+1)^2)/(1-x)^k", 0));
  }
}

