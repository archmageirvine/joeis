package irvine.oeis.a272;

import irvine.oeis.gf.EgfSequence;

/**
 * A272467 Expansion of e.g.f. (sin(2*x) + sin(3*x)) / sin(5*x).
 * @author Georg Fischer
 */
public class A272467 extends EgfSequence {

  /** Construct the sequence. */
  public A272467() {
    super(0, 2, "cos(x/2)/cos(5*x/2)");
  }
}
