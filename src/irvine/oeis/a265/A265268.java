package irvine.oeis.a265;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A265268 E.g.f.: Sum_{n&gt;=1} LambertW(x^n)^n / (1 + LambertW(x^n)) / n!.
 * @author Sean A. Irvine
 */
public class A265268 extends EgfSequence {

  /** Construct the sequence. */
  public A265268() {
    super(1, Series.createSum("((x^k - k)^k - (-k)^k) / k!", 0));
  }
}
