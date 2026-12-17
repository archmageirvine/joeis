package irvine.oeis.a007;

import irvine.oeis.gf.EgfSequence;

/**
 * A007286 E.g.f.: (sin x + cos 2x) / cos 3x.
 * @author Sean A. Irvine
 */
public class A007286 extends EgfSequence {

  /** Construct the sequence. */
  public A007286() {
    super(0, "(sin(x)+cos(2*x))/cos(3*x)");
  }
}
