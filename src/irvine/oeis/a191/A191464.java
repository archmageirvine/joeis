package irvine.oeis.a191;

import irvine.oeis.gf.EgfSequence;

/**
 * A191464 E.g.f. (1+sin(x))^sin(x).
 *
 * E.g.f.: (1+sin(x))^sin(x)
 * @author Georg Fischer
 */
public class A191464 extends EgfSequence {

  /** Construct the sequence. */
  public A191464() {
    super(0, "exp((log((1+sin(x)))*sin(x)))");
  }
}
