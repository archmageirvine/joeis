package irvine.oeis.a380;

import irvine.oeis.a000.A000009;
import irvine.oeis.transform.BinomialTransform;

/**
 * A380412 First term of the n-th differences of the strict partition numbers. Inverse zero-based binomial transform of A000009.
 * of A000009.
 * @author Gregory Morse
 */
public class A380412 extends BinomialTransform {

  /** Construct the sequence. */
  public A380412() {
    super(0, new A000009(), 0, true);
  }
}
