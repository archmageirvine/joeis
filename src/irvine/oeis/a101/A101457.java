package irvine.oeis.a101;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001622;

/**
 * A101457 Prime digits in the decimal expansion of golden ratio phi = (1 + sqrt 5 )/2.
 * @author Gregory Morse
 */
public class A101457 extends FilterSequence {

  /** Construct the sequence. */
  public A101457() {
    super(0, new A001622(), PRIME);
  }
}
