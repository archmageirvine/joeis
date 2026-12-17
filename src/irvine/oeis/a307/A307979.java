package irvine.oeis.a307;

import irvine.oeis.gf.EgfSequence;

/**
 * A307979 Expansion of e.g.f. exp((cosh(x) - cos(x))/2) (even powers only).
 * @author Sean A. Irvine
 */
public class A307979 extends EgfSequence {

  /** Construct the sequence. */
  public A307979() {
    super(0, 2, "exp(((cosh(x)-cos(x))/2))");
  }
}
