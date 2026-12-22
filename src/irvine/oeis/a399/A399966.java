package irvine.oeis.a399;

import irvine.oeis.gf.EgfSequence;

/**
 * A399966 Expansion of e.g.f. 1/(1 + log(1 - x) * cosh(x)).
 * @author Gregory Morse
 */
public class A399966 extends EgfSequence {

  /** Construct the sequence. */
  public A399966() {
    super(0, "(1/(1 + (log((1 - x))*cosh(x))))");
  }
}
