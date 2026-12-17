package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009340 E.g.f. log(1 + sin(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009340 extends EgfSequence {

  /** Construct the sequence. */
  public A009340() {
    super(0, "log(1+(sin(x)*exp(x)))");
  }
}
