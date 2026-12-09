package irvine.oeis.a377;

import irvine.oeis.a002.A002808;
import irvine.oeis.transform.BinomialTransform;

/**
 * A377036 First term of the n-th differences of the composite numbers. Inverse zero-based binomial transform of A002808.
 * A002808.
 * @author Gregory Morse
 */
public class A377036 extends BinomialTransform {

  /** Construct the sequence. */
  public A377036() {
    super(0, new A002808(), 0, true);
  }
}
