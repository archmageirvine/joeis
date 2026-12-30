package irvine.oeis.a395;

import irvine.oeis.a392.A392073;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A395325 Decimal expansion of e^2/(e^LambertW(e^2) + e^2).
 * @author Gregory Morse
 */
public class A395325 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A395325() {
    super(0, new A392073().getCR().add(1).inverse());
  }
}
