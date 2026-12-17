package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009343 Expansion of e.g.f. log(1+sin(x)/exp(x)).
 * @author Sean A. Irvine
 */
public class A009343 extends EgfSequence {

  /** Construct the sequence. */
  public A009343() {
    super(0, "log(1+(sin(x)/exp(x)))");
  }
}
