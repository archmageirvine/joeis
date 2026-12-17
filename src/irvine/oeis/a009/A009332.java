package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009332 Expansion of log(1+sin(x))*cos(x).
 * @author Sean A. Irvine
 */
public class A009332 extends EgfSequence {

  /** Construct the sequence. */
  public A009332() {
    super(0, "log(1+sin(x))*cos(x)");
  }
}
