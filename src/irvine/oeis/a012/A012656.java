package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012656 Expansion of e.g.f. tanh(tanh(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012656 extends EgfSequence {

  /** Construct the sequence. */
  public A012656() {
    super(0, "tanh((tanh(x)*log(1+x)))");
  }
}
