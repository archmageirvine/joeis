package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009642 Expansion of tan(log(1+x))*cos(x).
 * @author Sean A. Irvine
 */
public class A009642 extends EgfSequence {

  /** Construct the sequence. */
  public A009642() {
    super(0, "tan(log(1+x))*cos(x)");
  }
}
