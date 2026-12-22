package irvine.oeis.a382;

import irvine.oeis.DifferenceSequence;

/**
 * A382936 First differences of A382935.
 * @author Gregory Morse
 */
public class A382936 extends DifferenceSequence {

  /** Construct the sequence. */
  public A382936() {
    super(1, new A382935());
  }
}
