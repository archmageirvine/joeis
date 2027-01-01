package irvine.oeis.a360;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A360148 Decimal expansion of the nontrivial number x for which x^sqrt(2) = sqrt(2)^x.
 * @author Gregory Morse
 */
public class A360148 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A360148() {
    super(1, CR.THREE, CR.TEN, x -> x.log().divide(x).subtract(CR.SQRT2.log().divide(CR.SQRT2)));
  }
}
