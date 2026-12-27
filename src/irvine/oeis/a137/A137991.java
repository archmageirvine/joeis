package irvine.oeis.a137;

import irvine.oeis.a101.A101689;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A137991 Decimal expansion of the inverse of the number whose Engel expansion has the sequence of Fibonacci numbers (A000045) as coefficients.
 * @author Gregory Morse
 */
public class A137991 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A137991() {
    super(0, new A101689().getCR().inverse());
  }
}
