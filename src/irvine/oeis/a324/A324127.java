package irvine.oeis.a324;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a175.A175046;

/**
 * A324127 Partial sums of A175046.
 * @author Gregory Morse
 */
public class A324127 extends PartialSumSequence {

  /** Construct the sequence. */
  public A324127() {
    super(1, new A175046());
  }
}
