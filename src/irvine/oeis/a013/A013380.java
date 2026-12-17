package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013380 Expansion of e.g.f. sin(sin(x) - tanh(x)), odd powers only.
 * @author Sean A. Irvine
 */
public class A013380 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013380() {
    super(0, 3, 2, "sin((sin(x)-tanh(x)))");
  }
}
