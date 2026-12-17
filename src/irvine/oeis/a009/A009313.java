package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009313 Expansion of log(1+log(1+x))*cos(x).
 * @author Sean A. Irvine
 */
public class A009313 extends EgfSequence {

  /** Construct the sequence. */
  public A009313() {
    super(0, "log(1+log(1+x))*cos(x)");
  }
}
