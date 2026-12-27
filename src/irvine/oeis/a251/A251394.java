package irvine.oeis.a251;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a098.A098550;

/**
 * A251394 Indices of numbers in A098550, that are neither multiples of 2 nor multiples of 3, cf. A007310.
 * @author Gregory Morse
 */
public class A251394 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A251394() {
    super(1, 1, new A098550(), k -> k.isOdd() && k.mod(3) != 0);
  }
}
