package irvine.oeis.a227;

import irvine.oeis.a225.A225439;
import irvine.oeis.transform.HankelTransformSequence;

/**
 * A227143 Hankel determinants of order n of A225439(n): a(n)=det[A225439(i+j-2)], i,j=0..n, n&gt;=0.
 * @author Gregory Morse
 */
public class A227143 extends HankelTransformSequence {

  /** Construct the sequence. */
  public A227143() {
    super(0, new A225439());
  }
}
