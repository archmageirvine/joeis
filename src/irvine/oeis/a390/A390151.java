package irvine.oeis.a390;

import irvine.math.cr.CR;
import irvine.oeis.a351.A351401;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A390151 Decimal expansion of the absolute value of the sum of gamma function for all negative half integers.
 * @author Gregory Morse
 */
public class A390151 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A390151() {
    super(1, CR.PI.multiply(new A351401().getCR()));
  }
}
