package irvine.oeis.a323;

import irvine.oeis.a000.A000720;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A323164 a(n) = A000720(A323075(n)).
 * @author Gregory Morse
 */
public class A323164 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A323164() {
    super(1, new A000720(), new A323075());
  }
}
