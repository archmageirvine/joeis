package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009366 Expansion of log(1+tan(tan(x))).
 * @author Sean A. Irvine
 */
public class A009366 extends EgfSequence {

  /** Construct the sequence. */
  public A009366() {
    super(0, "log(1+tan(tan(x)))");
  }
}
