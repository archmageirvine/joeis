package irvine.oeis.a348;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A348727 Decimal expansion of the absolute value of one of the negative roots of Shanks' simplest cubic associated with the prime p = 37.
 * with the prime p = 37.
 * @author Gregory Morse
 */
public class A348727 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A348727() {
    super(0, new A348726().getCR().add(CR.ONE).inverse());
  }
}
