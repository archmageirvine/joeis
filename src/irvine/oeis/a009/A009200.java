package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009200 E.g.f. exp(sin(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009200 extends EgfSequence {

  /** Construct the sequence. */
  public A009200() {
    super(0, "exp(sin(log(1+x)))");
  }
}
