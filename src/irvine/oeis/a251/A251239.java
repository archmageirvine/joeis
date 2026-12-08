package irvine.oeis.a251;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a098.A098550;

/**
 * A251239 Indices of prime numbers in A098550.
 * @author Gregory Morse
 */
public class A251239 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A251239() {
    super(1, 1, new A098550(), PRIME);
  }
}
