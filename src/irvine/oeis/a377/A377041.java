package irvine.oeis.a377;

import irvine.oeis.a005.A005117;
import irvine.oeis.transform.BinomialTransform;

/**
 * A377041 First term of the n-th differences of the squarefree numbers. Inverse zero-based binomial transform of A005117.
 * A005117.
 * @author Gregory Morse
 */
public class A377041 extends BinomialTransform {

  /** Construct the sequence. */
  public A377041() {
    super(0, new A005117(), 0, true);
  }
}
