package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009363 Expansion of log(1+tan(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009363 extends EgfSequence {

  /** Construct the sequence. */
  public A009363() {
    super(0, "log(1+tan(log(1+x)))");
  }
}
