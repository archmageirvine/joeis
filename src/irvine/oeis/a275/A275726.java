package irvine.oeis.a275;

import irvine.oeis.a048.A048675;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A275726 A275725-polynomials evaluated at x=2: a(n) = A048675(A275725(n)).
 * @author Gregory Morse
 */
public class A275726 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A275726() {
    super(0, new A048675(), new A275725());
  }
}
