package irvine.oeis.a273;

import irvine.oeis.gf.EgfSequence;

/**
 * A273032 E.g.f.: (sin(2*x) + sin(5*x)) / sin(7*x).
 * @author Georg Fischer
 */
public class A273032 extends EgfSequence {

  /** Construct the sequence. */
  public A273032() {
    super(0, 2, "cos(3*x/2)/cos(7*x/2)");
  }
}
