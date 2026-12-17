package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009462 Expansion of sin(log(1+x)*cos(x)).
 * @author Sean A. Irvine
 */
public class A009462 extends EgfSequence {

  /** Construct the sequence. */
  public A009462() {
    super(0, "sin((log(1+x)*cos(x)))");
  }
}
