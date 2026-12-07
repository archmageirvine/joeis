package irvine.oeis.a166;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A166953 Number of ways of writing n as the sum of 3^n squares.
 * @author Sean A. Irvine
 */
public class A166953 extends GfSequence {

  /** Construct the sequence. */
  public A166953() {
    super(0, Series.createSum("(log(theta3((3^k)*x))^k)/k!", 0));
  }
}

