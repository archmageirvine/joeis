package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013241 Expansion of e.g.f. tanh(log(x+1) - tan(x)).
 * @author Sean A. Irvine
 */
public class A013241 extends EgfSequence {

  /** Construct the sequence. */
  public A013241() {
    super(0, "tanh((log(1+x)-tan(x)))");
  }
}
