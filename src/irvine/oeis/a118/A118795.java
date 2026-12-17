package irvine.oeis.a118;

import irvine.oeis.gf.EgfSequence;

/**
 * A118795 E.g.f.: -1 + exp(( 1 - sqrt(5 - 4*exp(x)) )/2).
 * @author Georg Fischer
 */
public class A118795 extends EgfSequence {

  /** Construct the sequence. */
  public A118795() {
    super(0, "exp((1-sqrt(5-4*exp(x)))/2)-1");
  }
}
