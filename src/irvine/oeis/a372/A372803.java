package irvine.oeis.a372;

import irvine.oeis.gf.EgfSequence;

/**
 * A372803 Expansion of e.g.f. exp(1 - exp(-x)) * (exp(-x) - 1) * (exp(-x) - 2).
 * @author Georg Fischer
 */
public class A372803 extends EgfSequence {

  /** Construct the sequence. */
  public A372803() {
    super(0, "(exp((1-exp((0-x))))*(exp((0-x))-1))*(exp((0-x))-2)");
  }
}
