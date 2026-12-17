package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013185 E.g.f.: log(cosh(x)+log(x+1)).
 * @author Sean A. Irvine
 */
public class A013185 extends EgfSequence {

  /** Construct the sequence. */
  public A013185() {
    super(0, "log((cosh(x)+log(1+x)))");
  }
}
