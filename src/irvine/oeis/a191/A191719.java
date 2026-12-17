package irvine.oeis.a191;

import irvine.oeis.gf.EgfSequence;

/**
 * A191719 Expansion of e.g.f. arctan(x*exp(x)).
 * @author Georg Fischer
 */
public class A191719 extends EgfSequence {

  /** Construct the sequence. */
  public A191719() {
    super(0, "atan((x*exp(x)))");
  }
}
