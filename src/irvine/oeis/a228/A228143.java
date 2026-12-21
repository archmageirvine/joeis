package irvine.oeis.a228;

import irvine.oeis.a005.A005259;
import irvine.oeis.transform.HankelTransformSequence;

/**
 * A228143 Determinant of the (n+1) X (n+1) Hankel-type matrix with (i,j)-entry equal to A005259(i+j) for all i,j = 0,...,n.
 * @author Gregory Morse
 */
public class A228143 extends HankelTransformSequence {

  /** Construct the sequence. */
  public A228143() {
    super(1, new A005259());
    setOffset(0);
  }
}
