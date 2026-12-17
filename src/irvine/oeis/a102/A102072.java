package irvine.oeis.a102;

import irvine.oeis.gf.EgfSequence;

/**
 * A102072 E.g.f. sec(arcsinh(x)) = cosec(arccosh(x)) (even powers only).
 * @author Georg Fischer
 */
public class A102072 extends EgfSequence {

  /** Construct the sequence. */
  public A102072() {
    super(0, 2, "1/cos(asinh(x))");
  }
}
