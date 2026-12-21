package irvine.oeis.a292;

import irvine.oeis.a005.A005651;
import irvine.oeis.transform.EulerTransform;

/**
 * A292713 Number of multisets of nonempty words with a total of n letters over n-ary alphabet such that within each word every letter of the alphabet is at least as frequent as the subsequent alphabet letter.
 * @author Gregory Morse
 */
public class A292713 extends EulerTransform {

  /** Construct the sequence. */
  public A292713() {
    super(0, new A005651().skip(1), 1);
  }
}
