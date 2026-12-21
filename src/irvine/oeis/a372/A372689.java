package irvine.oeis.a372;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a029.A029931;

/**
 * A372689 Positive integers whose binary indices (positions of ones in reversed binary expansion) sum to a prime number.
 * @author Gregory Morse
 */
public class A372689 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A372689() {
    super(1, 1, new A029931().skip(), PRIME);
  }
}
