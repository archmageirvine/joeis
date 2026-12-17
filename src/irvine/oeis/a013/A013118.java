package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013118 Expansion of e.g.f. sin(tanh(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A013118 extends EgfSequence {

  /** Construct the sequence. */
  public A013118() {
    super(0, "sin((tanh(x)+log(1+x)))");
  }
}
