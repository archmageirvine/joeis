package irvine.oeis.a382;

import irvine.oeis.a046.A046100;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A382906 The powerful part of the n-th biquadratefree number.
 * @author Gregory Morse
 */
public class A382906 extends PairTransformSequence {

  /** Construct the sequence. */
  public A382906() {
    super(1, new A046100(), new A382905(), (n, u, v) -> u.divide(v));
  }
}
