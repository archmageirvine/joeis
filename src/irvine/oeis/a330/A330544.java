package irvine.oeis.a330;

import irvine.oeis.gf.EgfProductSequence;

/**
 * A330544 Expansion of e.g.f. Product_{k&gt;=1} (1 + arctanh(x^k)).
 * @author Gregory Morse
 */
public class A330544 extends EgfProductSequence {

  /** Construct the sequence. */
  public A330544() {
    super(1, "(1+atanh(x))");
  }
}
