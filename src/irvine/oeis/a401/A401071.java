package irvine.oeis.a401;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a402.A402598;

/**
 * A401071 Numbers that are not divisible by the sum of the divisors of their largest unitary divisor that is a square.
 * @author Gregory Morse
 */
public class A401071 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A401071() {
    super(1, 1, new A402598(), 0);
  }
}
