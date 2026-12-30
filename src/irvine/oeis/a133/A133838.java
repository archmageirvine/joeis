package irvine.oeis.a133;

import irvine.oeis.a094.A094090;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A133838 Decimal expansion of the value at which Planck's radiation function achieves its maximum.
 * @author Gregory Morse
 */
public class A133838 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A133838() {
    super(0, new A094090().getCR().inverse());
  }
}
