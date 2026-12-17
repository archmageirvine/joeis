package irvine.oeis.a272;

import irvine.oeis.gf.EgfSequence;

/**
 * A272462 E.g.f.: (sin(3^2*x) + sin(4^2*x)) / sin(5^2*x).
 * @author Georg Fischer
 */
public class A272462 extends EgfSequence {

  /** Construct the sequence. */
  public A272462() {
    super(0, 2, "(cos(3^2*x)+cos(4^2*x))/(1+cos(5^2*x))");
  }
}
