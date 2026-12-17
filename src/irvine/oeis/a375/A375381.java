package irvine.oeis.a375;

import irvine.oeis.gf.EgfSequence;

/**
 * A375381 E.g.f.: (exp(-x) - exp(x) - 2)/(exp(-x) + exp(x) - 4).
 * @author Georg Fischer
 */
public class A375381 extends EgfSequence {

  /** Construct the sequence. */
  public A375381() {
    super(0, "((exp((0-x))-exp(x))-2)/((exp((0-x))+exp(x))-4)");
  }
}
