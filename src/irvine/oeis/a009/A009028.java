package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009028 Expansion of cos(log(1+x)*cos(x)).
 * @author Sean A. Irvine
 */
public class A009028 extends EgfSequence {

  /** Construct the sequence. */
  public A009028() {
    super(0, "cos((log(1+x)*cos(x)))");
  }
}
