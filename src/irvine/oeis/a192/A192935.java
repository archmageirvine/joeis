package irvine.oeis.a192;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A192935 E.g.f.: Sum_{n&gt;=0} ((1+x)^n - 1)^n / n!.
 * @author Sean A. Irvine
 */
public class A192935 extends EgfSequence {

  /** Construct the sequence. */
  public A192935() {
    super(0, Series.createSum("((1+x)^k - 1)^k / k!", 0));
  }
}
