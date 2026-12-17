package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009442 E.g.f. log(1 + x/cos(x)).
 * @author Sean A. Irvine
 */
public class A009442 extends EgfSequence {

  /** Construct the sequence. */
  public A009442() {
    super(0, "log(1+(x/cos(x)))");
  }
}
