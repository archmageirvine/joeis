package irvine.oeis.a100;

import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A100863 Decimal expansion of the square of the constant (A100338) which has the continued fraction expansion equal to A006519 (highest power of 2 dividing n).
 * @author Gregory Morse
 */
public class A100863 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A100863() {
    super(1, new A100338().getCR().square());
  }
}
