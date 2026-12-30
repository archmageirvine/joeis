package irvine.oeis.a401;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a402.A402598;

/**
 * A401070 Numbers that are divisible by the sum of the divisors of their largest unitary divisor that is a square.
 * @author Gregory Morse
 */
public class A401070 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A401070() {
    super(1, 1, new A402598(), 1);
  }
}
