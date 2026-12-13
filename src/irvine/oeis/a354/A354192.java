package irvine.oeis.a354;

import irvine.oeis.FixedPointPositionSequence;
import irvine.oeis.a267.A267099;

/**
 * A354192 Fixed points of permutation A267099.
 * @author Gregory Morse
 */
public class A354192 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A354192() {
    super(1, new A267099(), 1);
  }
}
