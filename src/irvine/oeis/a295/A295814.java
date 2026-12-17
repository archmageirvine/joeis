package irvine.oeis.a295;

import irvine.oeis.a296.A296175;

/**
 * A295814 G.f. A(x) satisfies: G(A(x)) = exp(x), where G(x) equals the e.g.f. of A296174.
 * @author Gregory Morse
 */
public class A295814 extends A295813 {

  /** Construct the sequence. */
  public A295814() {
    super(new A296175());
  }
}
