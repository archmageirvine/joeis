package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009019 Expansion of cos(log(1 + sin(x))).
 * @author Sean A. Irvine
 */
public class A009019 extends EgfSequence {

  /** Construct the sequence. */
  public A009019() {
    super(0, "cos(log(1+sin(x)))");
  }
}
