package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009656 Expansion of tan(sin(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009656 extends EgfSequence {

  /** Construct the sequence. */
  public A009656() {
    super(0, "tan(sin(log(1+x)))");
  }
}
