package irvine.oeis.a377;

import irvine.oeis.a013.A013929;
import irvine.oeis.transform.BinomialTransform;

/**
 * A377049 First term of the n-th differences of the nonsquarefree numbers. Inverse zero-based binomial transform of A013929.
 * A013929.
 * @author Gregory Morse
 */
public class A377049 extends BinomialTransform {

  /** Construct the sequence. */
  public A377049() {
    super(0, new A013929(), 0, true);
  }
}
