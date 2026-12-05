package irvine.oeis.a166;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A166947 Number of ways of writing n as the sum of 2^n squares.
 * @author Sean A. Irvine
 */
public class A166947 extends GfSequence {

  /** Construct the sequence. */
  public A166947() {
    super(0, Series.createSum("(log(theta3((2^k)*x))^k)/k!", 0));
  }
}

