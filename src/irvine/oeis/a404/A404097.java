package irvine.oeis.a404;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A404097 Decimal expansion of (1/3)*log(2) + (1/2)*log(3).
 * @author Gregory Morse
 */
public class A404097 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A404097() {
    super(0, CR.valueOf(108).log().divide(6));
  }
}
