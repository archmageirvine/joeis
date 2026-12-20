package irvine.oeis.a029;

import irvine.oeis.gf.EgfSequence;

/**
 * A029585 E.g.f. 1/(1+sin(x)+sin(x)^2).
 * @author Sean A. Irvine
 */
public class A029585 extends EgfSequence {

  /** Construct the sequence. */
  public A029585() {
    super(0, "1/(1+sin(x)+sin(x)^2)");
  }
}
