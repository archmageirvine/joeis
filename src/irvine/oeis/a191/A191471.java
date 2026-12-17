package irvine.oeis.a191;

import irvine.oeis.gf.EgfSequence;

/**
 * A191471 E.g.f. (1+arctan(x))^arctan(x).
 *
 * E.g.f.: (1+arctan(x))^arctan(x)
 * @author Georg Fischer
 */
public class A191471 extends EgfSequence {

  /** Construct the sequence. */
  public A191471() {
    super(0, "exp((log((1+atan(x)))*atan(x)))");
  }
}
