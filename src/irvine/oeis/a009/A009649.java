package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009649 Expansion of tan(log(1+x)*cos(x)).
 * @author Sean A. Irvine
 */
public class A009649 extends EgfSequence {

  /** Construct the sequence. */
  public A009649() {
    super(0, "tan((log(1+x)*cos(x)))");
  }
}
