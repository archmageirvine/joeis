package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367979 Expansion of e.g.f. exp(-x) / (2 - exp(3*x)).
 * @author Georg Fischer
 */
public class A367979 extends EgfSequence {

  /** Construct the sequence. */
  public A367979() {
    super(0, "exp((0-x))/(2-exp((3*x)))");
  }
}
