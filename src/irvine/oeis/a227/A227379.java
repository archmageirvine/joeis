package irvine.oeis.a227;

import irvine.oeis.a225.A225439;
import irvine.oeis.transform.HankelTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A227379 Hankel determinants of order n of A225439(n): a(n) = det[A225439(i+j-1)], i,j=0..n, n&gt;=0.
 * @author Gregory Morse
 */
public class A227379 extends HankelTransformSequence {

  /** Construct the sequence. */
  public A227379() {
    super(0, new SimpleTransformSequence(0, new A225439().skip(1), v -> v));
  }
}
