package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009726 Expansion of tan(x)*cos(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009726 extends EgfSequence {

  /** Construct the sequence. */
  public A009726() {
    super(0, "cos(log(1+x))*tan(x)");
  }
}
