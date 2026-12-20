package irvine.oeis.a029;

import irvine.oeis.gf.EgfSequence;

/**
 * A029583 Expansion of sin x + cos x + tan x + sec x.
 * @author Sean A. Irvine
 */
public class A029583 extends EgfSequence {

  /** Construct the sequence. */
  public A029583() {
    super(0, "sin(x)+cos(x)+tan(x)+1/cos(x)");
  }
}
