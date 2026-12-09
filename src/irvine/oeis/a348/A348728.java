package irvine.oeis.a348;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A348728 Decimal expansion of the absolute value of one of the negative roots of Shanks' simplest cubic associated with the prime p = 37.
 * with the prime p = 37.
 * @author Gregory Morse
 */
public class A348728 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A348728() {
    super(1, CR.ONE.add(new A348726().getCR().inverse()));
  }
}
