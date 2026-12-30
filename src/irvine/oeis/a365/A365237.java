package irvine.oeis.a365;

import irvine.oeis.a033.A033307;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A365237 Decimal expansion of 1/A033307 (decimal Champernowne constant).
 * @author Gregory Morse
 */
public class A365237 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A365237() {
    super(1, DecimalExpansionSequence.create(new A033307()).getCR().inverse());
  }
}
