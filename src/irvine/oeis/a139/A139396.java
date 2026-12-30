package irvine.oeis.a139;

import irvine.math.cr.CR;
import irvine.oeis.a238.A238234;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A139396 Decimal expansion of the alternating sum 1/p(1) + 1/(p(2)*p(3)) - 1/(p(4)*p(5)*p(6)) + 1/(p(7)*p(8)*p(9)*p(10)) - ..., where p(n) is the n-th prime.
 * @author Gregory Morse
 */
public class A139396 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A139396() {
    super(0, CR.ONE.subtract(new A238234().getCR()));
  }
}
