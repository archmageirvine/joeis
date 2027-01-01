package irvine.oeis.a176;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a037.A037278;

/**
 * A176554 Numbers n such that concatenations of divisors of n are nonprime.
 * @author Gregory Morse
 */
public class A176554 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A176554() {
    super(1, 1, new A037278(), FilterSequence.NONPRIME);
  }
}
