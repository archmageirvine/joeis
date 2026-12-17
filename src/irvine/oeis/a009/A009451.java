package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009451 Expansion of sin(log(1+sinh(x))).
 * @author Sean A. Irvine
 */
public class A009451 extends EgfSequence {

  /** Construct the sequence. */
  public A009451() {
    super(0, "sin(log(1+sinh(x)))");
  }
}
