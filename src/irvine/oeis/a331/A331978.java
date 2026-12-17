package irvine.oeis.a331;

import irvine.oeis.gf.EgfSequence;

/**
 * A331978 E.g.f.: -log(2 - cosh(x)) (even powers only).
 *
 * E.g.f.: -log(2 - cosh(x)), even powers
 * @author Georg Fischer
 */
public class A331978 extends EgfSequence {

  /** Construct the sequence. */
  public A331978() {
    super(0, 2, "-log((2-cosh(x)))");
  }
}
