package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009369 Expansion of log(1+tan(x))*cos(x).
 * @author Sean A. Irvine
 */
public class A009369 extends EgfSequence {

  /** Construct the sequence. */
  public A009369() {
    super(0, "log(1+tan(x))*cos(x)");
  }
}
