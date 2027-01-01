package irvine.oeis.a100;

import irvine.oeis.a003.A003957;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A100547 Decimal expansion of -cos(2^19*r) where r ~ 0.739085 is the root of cos x = x (A003957).
 * @author Gregory Morse
 */
public class A100547 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A100547() {
    super(0, DecimalExpansionSequence.create(new A003957()).getCR().shiftLeft(19).cos().negate());
  }
}
