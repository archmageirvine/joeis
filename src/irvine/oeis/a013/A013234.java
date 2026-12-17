package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013234 Expansion of e.g.f. sin(log(x+1) - tan(x)).
 * @author Sean A. Irvine
 */
public class A013234 extends EgfSequence {

  /** Construct the sequence. */
  public A013234() {
    super(0, "sin((log(1+x)-tan(x)))");
  }
}
