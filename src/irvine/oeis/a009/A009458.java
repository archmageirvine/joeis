package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009458 Expansion of sin(log(1+x))*log(1+x).
 * @author Sean A. Irvine
 */
public class A009458 extends EgfSequence {

  /** Construct the sequence. */
  public A009458() {
    super(0, "sin(log(1+x))*log(1+x)");
  }
}
