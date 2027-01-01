package irvine.oeis.a280;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A280351 Expansion of Sum_{k&gt;=0} (x/(1 - x))^(k^3).
 * @author Gregory Morse
 */
public class A280351 extends GfSequence {

  /** Construct the sequence. */
  public A280351() {
    super(0, Series.createSum("(x/(1-x))^(k^3)", 0));
  }
}
