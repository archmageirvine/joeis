package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009338 Expansion of log(1+sin(x)*cos(x)).
 * @author Sean A. Irvine
 */
public class A009338 extends EgfSequence {

  /** Construct the sequence. */
  public A009338() {
    super(0, "log(1+(sin(x)*cos(x)))");
  }
}
