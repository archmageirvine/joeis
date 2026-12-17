package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012777 Expansion of e.g.f. arctanh(sec(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012777 extends EgfSequence {

  /** Construct the sequence. */
  public A012777() {
    super(0, "atanh((sec(x)*log(1+x)))");
  }
}
