package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009326 Expansion of e.g.f.: log(1+sin(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009326 extends EgfSequence {

  /** Construct the sequence. */
  public A009326() {
    super(0, "log(1+sin(log(1+x)))");
  }
}
