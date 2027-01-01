package irvine.oeis.a348;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A348359 Decimal expansion of the nontrivial number x for which x^phi = phi^x, where phi is the golden ratio (1+sqrt(5))/2.
 * @author Gregory Morse
 */
public class A348359 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A348359() {
    super(1, CR.THREE, CR.TEN, x -> x.log().divide(x).subtract(CR.PHI.log().divide(CR.PHI)));
  }
}
