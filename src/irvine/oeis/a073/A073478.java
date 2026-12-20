package irvine.oeis.a073;

import irvine.oeis.gf.EgfSequence;

/**
 * A073478 Expansion of (1+x)^(1/(1-x)).
 * @author Sean A. Irvine
 */
public class A073478 extends EgfSequence {

  /** Construct the sequence. */
  public A073478() {
    super(0, "exp(log(1+x)/(1-x))");
  }
}
