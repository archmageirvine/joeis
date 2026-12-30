package irvine.oeis.a005;

import irvine.oeis.transform.InverseEulerTransform;

/**
 * A005642 Number of 2-diregular connected digraphs with n nodes.
 * @author Gregory Morse
 */
public class A005642 extends InverseEulerTransform {

  /** Construct the sequence. */
  public A005642() {
    super(1, new A005641().prepend(0));
    super.next();
    setOffset(2);
  }
}
