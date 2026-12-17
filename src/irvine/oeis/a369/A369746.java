package irvine.oeis.a369;

import irvine.oeis.gf.EgfSequence;

/**
 * A369746 Expansion of e.g.f. exp( 3 * (1-sqrt(1-2*x)) ).
 * @author Georg Fischer
 */
public class A369746 extends EgfSequence {

  /** Construct the sequence. */
  public A369746() {
    super(0, "exp(((3*x^0)*(1-sqrt((1-(2*x))))))");
  }
}
