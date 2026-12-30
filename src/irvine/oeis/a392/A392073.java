package irvine.oeis.a392;

import irvine.oeis.a226.A226571;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A392073 Decimal expansion of 1/LambertW(e^2).
 * @author Gregory Morse
 */
public class A392073 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A392073() {
    super(0, new A226571().getCR().inverse());
  }
}
