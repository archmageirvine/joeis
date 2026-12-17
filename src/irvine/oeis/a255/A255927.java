package irvine.oeis.a255;

import irvine.oeis.gf.EgfSequence;

/**
 * A255927 a(n) = (3/4) * Sum_{k&gt;=0} (3*k)^n/4^k.
 *
 * E.g.f.: 3/(4-exp(3*x))
 * @author Georg Fischer
 */
public class A255927 extends EgfSequence {

  /** Construct the sequence. */
  public A255927() {
    super(0, "3/(4-exp((3*x)))");
  }
}
