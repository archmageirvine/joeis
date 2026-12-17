package irvine.oeis.a117;

import irvine.oeis.gf.EgfSequence;

/**
 * A117415 E.g.f. (x*tan(x)-x^2)/8 (even powers only).
 * @author Georg Fischer
 */
public class A117415 extends EgfSequence {

  /** Construct the sequence. */
  public A117415() {
    super(0, 2, "(x*tan(x)-x^2)/8");
  }
}
