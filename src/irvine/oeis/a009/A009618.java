package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009618 Expansion of sinh(x)*cos(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009618 extends EgfSequence {

  /** Construct the sequence. */
  public A009618() {
    super(0, "cos(log(1+x))*sinh(x)");
  }
}
