package irvine.oeis.a245;

import irvine.oeis.a060.A060006;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A245324 Decimal expansion of c_1, a constant associated with the computation of the maximal modulus of an algebraic integer.
 * @author Gregory Morse
 */
public class A245324 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A245324() {
    super(0, new A060006().getCR().log().multiply(3).divide(2));
  }
}
