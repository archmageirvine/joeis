package irvine.oeis.a284;

import irvine.oeis.a000.A000120;
import irvine.oeis.a003.A003418;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A284002 a(n) = A072411(A283477(n)).
 * @author Gregory Morse
 */
public class A284002 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A284002() {
    // With k distinct primorials, the prime exponents attain each of 1 through k.
    super(0, new A003418(), new A000120());
  }
}
