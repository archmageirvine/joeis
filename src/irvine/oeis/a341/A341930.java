package irvine.oeis.a341;

import irvine.math.cr.CR;
import irvine.oeis.a249.A249270;
import irvine.oeis.a340.A340469;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;

/**
 * A341930 Decimal expansion of (A249270 + A340469)/2.
 * @author Gregory Morse
 */
public class A341930 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A341930() {
    super(new A249270().getCR().add(new A340469().getCR()).divide(CR.valueOf(2)));
  }
}
