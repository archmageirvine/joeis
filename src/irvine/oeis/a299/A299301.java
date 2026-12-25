package irvine.oeis.a299;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a300.A300000;

/**
 * A299301 Partial sums of A300000.
 * @author Gregory Morse
 */
public class A299301 extends PartialSumSequence {

  /** Construct the sequence. */
  public A299301() {
    super(1, new A300000());
  }
}
