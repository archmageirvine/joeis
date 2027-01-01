package irvine.oeis.a333;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a005.A005231;

/**
 * A333503 Differences between consecutive odd abundant numbers.
 * @author Gregory Morse
 */
public class A333503 extends DifferenceSequence {

  /** Construct the sequence. */
  public A333503() {
    super(1, new A005231());
  }
}
