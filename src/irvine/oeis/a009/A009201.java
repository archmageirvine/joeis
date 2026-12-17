package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009201 E.g.f. exp(sin(sin(x))).
 * @author Sean A. Irvine
 */
public class A009201 extends EgfSequence {

  /** Construct the sequence. */
  public A009201() {
    super(0, "exp(sin(sin(x)))");
  }
}
