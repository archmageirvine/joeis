package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009469 Expansion of sin(sin(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009469 extends EgfSequence {

  /** Construct the sequence. */
  public A009469() {
    super(0, "sin(sin(log(1+x)))");
  }
}
