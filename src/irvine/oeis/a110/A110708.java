package irvine.oeis.a110;

import irvine.oeis.gf.EgfSequence;

/**
 * A110708 E.g.f. log(1+arctan(x)).
 *
 * E.g.f.: log(1+arctan(x))
 * @author Georg Fischer
 */
public class A110708 extends EgfSequence {

  /** Construct the sequence. */
  public A110708() {
    super(0, "log((1+atan(x)))");
  }
}
