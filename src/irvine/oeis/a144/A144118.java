package irvine.oeis.a144;

import irvine.oeis.DifferenceSequence;

/**
 * A144118 Number of non-Fibonacci parts in the last section of the set of partitions of n.
 * @author Gregory Morse
 */
public class A144118 extends DifferenceSequence {

  /** Construct the sequence. */
  public A144118() {
    super(1, new A144116().prepend(0));
  }
}
