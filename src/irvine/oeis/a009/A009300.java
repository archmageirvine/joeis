package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009300 Expansion of exp(x/cos(x)).
 * @author Sean A. Irvine
 */
public class A009300 extends EgfSequence {

  /** Construct the sequence. */
  public A009300() {
    super(0, "exp((x/cos(x)))");
  }
}
