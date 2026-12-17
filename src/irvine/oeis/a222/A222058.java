package irvine.oeis.a222;

import irvine.oeis.gf.EgfSequence;

/**
 * A222058 Harmonic-geometric numbers.
 *
 * E.g.f.: -log(2 - exp(x))/(2 - exp(x))
 * @author Georg Fischer
 */
public class A222058 extends EgfSequence {

  /** Construct the sequence. */
  public A222058() {
    super(0, "-(log((2-exp(x)))/(2-exp(x)))");
  }
}
