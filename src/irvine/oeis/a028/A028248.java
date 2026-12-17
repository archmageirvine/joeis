package irvine.oeis.a028;

import irvine.oeis.gf.EgfSequence;

/**
 * A028248 Expansion of exp(exp(exp(x) - 1 - x) - 1).
 * @author Sean A. Irvine
 */
public class A028248 extends EgfSequence {

  /** Construct the sequence. */
  public A028248() {
    super(0, "exp((exp((exp(x)-(1+x)))-1))");
  }
}
