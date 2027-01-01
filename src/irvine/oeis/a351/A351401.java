package irvine.oeis.a351;

import irvine.math.cr.CR;
import irvine.oeis.a099.A099288;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A351401 Decimal expansion of erfi(1)/e, where erfi is the imaginary error function.
 * @author Gregory Morse
 */
public class A351401 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A351401() {
    super(0, new A099288().getCR().divide(CR.E));
  }
}
