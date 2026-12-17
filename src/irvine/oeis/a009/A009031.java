package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009031 Expansion of cos(x*log(1+x)).
 * @author Sean A. Irvine
 */
public class A009031 extends EgfSequence {

  /** Construct the sequence. */
  public A009031() {
    super(0, "cos((x*log(1+x)))");
  }
}
