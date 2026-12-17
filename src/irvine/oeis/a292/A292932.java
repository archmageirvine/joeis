package irvine.oeis.a292;

import irvine.oeis.gf.EgfSequence;

/**
 * A292932 Number of quasitrivial semigroups on an arbitrary n-element set.
 *
 * E.g.f.: 1/(3 + x - 2*exp(x))
 * @author Georg Fischer
 */
public class A292932 extends EgfSequence {

  /** Construct the sequence. */
  public A292932() {
    super(0, "1/((3+x)-(2*exp(x)))");
  }
}
