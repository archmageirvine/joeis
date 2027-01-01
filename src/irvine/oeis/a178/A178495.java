package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a084.A084680;

/**
 * A178495 Numbers k whose sum of digits equals the period of 1/k.
 * @author Gregory Morse
 */
public class A178495 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A178495() {
    super(1, 1, new A084680(), (k, v) -> v.equals(Functions.DIGIT_SUM.z(k)));
  }
}
