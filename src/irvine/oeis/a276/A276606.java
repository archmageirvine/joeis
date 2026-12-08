package irvine.oeis.a276;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a254.A254100;

/**
 * A276606 First differences of postludic numbers: a(n) = A254100(1+n) - A254100(n).
 * @author Gregory Morse
 */
public class A276606 extends DifferenceSequence {

  /** Construct the sequence. */
  public A276606() {
    super(1, new A254100());
  }
}
