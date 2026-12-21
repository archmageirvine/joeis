package irvine.oeis.a100;

import irvine.oeis.a000.A000523;
import irvine.oeis.cons.DecimalExpansionFromContinuedFractionSequence;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A100610 Decimal expansion of the constant whose continued fraction representation is [A000523(1); A000523(2), A000523(3), A000523(4), ...] for all positive integers. Note A000523(n) is floor(log_2(n)).
 * @author Gregory Morse
 */
public class A100610 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A100610() {
    super(0, new DecimalExpansionFromContinuedFractionSequence(0, new A000523().skip(1)).getCR().inverse());
  }
}
