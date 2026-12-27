package irvine.oeis.a251;

import irvine.oeis.transform.RunLengthTransform;

/**
 * A251768 Run lengths in A251539.
 * @author Gregory Morse
 */
public class A251768 extends RunLengthTransform {

  /** Construct the sequence. */
  public A251768() {
    super(1, new A251539());
  }
}
