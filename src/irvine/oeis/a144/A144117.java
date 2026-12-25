package irvine.oeis.a144;

import irvine.oeis.DifferenceSequence;

/**
 * A144117 Number of Fibonacci parts in the last section of the set of partitions of n.
 * @author Gregory Morse
 */
public class A144117 extends DifferenceSequence {

  /** Construct the sequence. */
  public A144117() {
    super(1, new A144115().prepend(0));
  }
}
