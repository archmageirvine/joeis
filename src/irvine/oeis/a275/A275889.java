package irvine.oeis.a275;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a199.A199134;

/**
 * A275889 First differences of A199134.
 * @author Gregory Morse
 */
public class A275889 extends DifferenceSequence {

  /** Construct the sequence. */
  public A275889() {
    super(1, new A199134());
  }
}
