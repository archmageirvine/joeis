package irvine.oeis.a303;

import irvine.oeis.DifferenceSequence;

/**
 * A303598 First differences of A303597.
 * @author Gregory Morse
 */
public class A303598 extends DifferenceSequence {

  /** Construct the sequence. */
  public A303598() {
    super(0, new A303597());
  }
}
