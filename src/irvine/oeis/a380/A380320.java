package irvine.oeis.a380;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a377.A377092;

/**
 * A380320 First differences of A377092.
 * @author Gregory Morse
 */
public class A380320 extends DifferenceSequence {

  /** Construct the sequence. */
  public A380320() {
    super(0, new A377092());
  }
}
