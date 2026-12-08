package irvine.oeis.a101;

import irvine.oeis.transform.BinomialTransform;

/**
 * A101911 Binomial transform of A101910, where A101910(n) = a(A000120(n-1)) for n&gt;0 with A101910(0) = 1.
 * @author Gregory Morse
 */
public class A101911 extends BinomialTransform {

  /** Construct the sequence. */
  public A101911() {
    super(0, new A101910());
  }
}
