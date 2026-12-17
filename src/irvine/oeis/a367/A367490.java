package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367490 Expansion of e.g.f. -x * log(4 - 3*exp(x)).
 * @author Georg Fischer
 */
public class A367490 extends EgfSequence {

  /** Construct the sequence. */
  public A367490() {
    super(0, "0-(x*log((4-(3*exp(x)))))");
  }
}
