package irvine.oeis.a171;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a000.A000045;
import irvine.oeis.a144.A144712;

/**
 * A171159 Ordered Fibonomial coefficients (A144712) which are not Fibonacci numbers (A000045).
 * @author Gregory Morse
 */
public class A171159 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A171159() {
    super(new A144712(), new A000045().skip());
  }
}
