package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009507 Expansion of sin(tan(x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009507 extends EgfSequence {

  /** Construct the sequence. */
  public A009507() {
    super(0, "sin(tan(x))*exp(x)");
  }
}
