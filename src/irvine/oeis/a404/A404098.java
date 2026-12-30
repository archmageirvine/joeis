package irvine.oeis.a404;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A404098 Decimal expansion of (1/2)*log(2) + (3/4)*log(3).
 * @author Gregory Morse
 */
public class A404098 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A404098() {
    super(1, CR.valueOf(108).log().divide(4));
  }
}
