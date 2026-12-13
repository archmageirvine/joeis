package irvine.oeis.a163;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A163533 The change in Y-coordinate when moving from the n-1:th to the n-th point in the Peano curve A163334.
 * @author Gregory Morse
 */
public class A163533 extends PrependSequence {

  /** Construct the sequence. */
  public A163533() {
    super(0, new DifferenceSequence(1, new A163529()), 0);
  }
}
