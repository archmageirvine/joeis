package irvine.oeis.a029;

import irvine.oeis.gf.EgfSequence;

/**
 * A029584 Expansion of cos x + tan x + sec x.
 * @author Sean A. Irvine
 */
public class A029584 extends EgfSequence {

  /** Construct the sequence. */
  public A029584() {
    super(0, "cos(x)+tan(x)+1/cos(x)");
  }
}
