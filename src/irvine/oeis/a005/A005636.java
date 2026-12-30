package irvine.oeis.a005;

import irvine.oeis.transform.InverseEulerTransform;

/**
 * A005636 Number of n-node connected graphs without points of degree 2.
 * @author Gregory Morse
 */
public class A005636 extends InverseEulerTransform {

  /** Construct the sequence. */
  public A005636() {
    super(1, new A005637().skip(1));
  }
}
