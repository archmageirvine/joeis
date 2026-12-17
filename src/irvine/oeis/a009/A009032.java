package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009032 Expansion of cos(log(1+x)/cos(x)).
 * @author Sean A. Irvine
 */
public class A009032 extends EgfSequence {

  /** Construct the sequence. */
  public A009032() {
    super(0, "cos((log(1+x)/cos(x)))");
  }
}
