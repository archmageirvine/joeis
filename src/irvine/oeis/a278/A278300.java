package irvine.oeis.a278;

import irvine.oeis.a238.A238261;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A278300 Decimal expansion of a constant related to the asymptotics of A204249.
 * @author Gregory Morse
 */
public class A278300 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A278300() {
    super(1, new A238261().getCR().divide(2));
  }
}
