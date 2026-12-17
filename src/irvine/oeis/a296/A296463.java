package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296463 Expansion of e.g.f. arcsinh(x)*arctanh(x) (even powers only).
 * @author Georg Fischer
 */
public class A296463 extends EgfSequence {

  /** Construct the sequence. */
  public A296463() {
    super(0, 2, "asinh(x)*atanh(x)");
  }
}
