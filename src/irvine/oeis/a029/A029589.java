package irvine.oeis.a029;

import irvine.oeis.gf.EgfSequence;

/**
 * A029589 Expansion of (1+sin(x)+sin(x)^2)/(1-sin(x)+sin(x)^2).
 * @author Sean A. Irvine
 */
public class A029589 extends EgfSequence {

  /** Construct the sequence. */
  public A029589() {
    super(0, "(1+sin(x)+sin(x)^2)/(1-sin(x)+sin(x)^2)");
  }
}
