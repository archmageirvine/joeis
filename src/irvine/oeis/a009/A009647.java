package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009647 Expansion of tan(log(1+x))/cosh(x).
 * @author Sean A. Irvine
 */
public class A009647 extends EgfSequence {

  /** Construct the sequence. */
  public A009647() {
    super(0, "tan(log(1+x))/cosh(x)");
  }
}
