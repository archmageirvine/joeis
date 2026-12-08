package irvine.oeis.a138;

import irvine.oeis.transform.BinomialTransform;

/**
 * A138736 Inverse binomial transform of A138737.
 * @author Gregory Morse
 */
public class A138736 extends BinomialTransform {

  /** Construct the sequence. */
  public A138736() {
    super(0, new A138737(), 0, true);
  }
}
