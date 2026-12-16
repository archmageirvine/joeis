package irvine.oeis.a276;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a273.A273670;

/**
 * A276948 First differences of A273670: a(n) = A273670(n) - A273670(n-1).
 * @author Gregory Morse
 */
public class A276948 extends DifferenceSequence {

  /** Construct the sequence. */
  public A276948() {
    super(1, new A273670());
  }
}
