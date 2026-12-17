package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012001 E.g.f.: -tan(log(cos(x))), even powers only.
 * @author Sean A. Irvine
 */
public class A012001 extends EgfSequence {

  /** Construct the sequence. */
  public A012001() {
    super(0, 2, "-tan(log(cos(x)))");
  }
}
