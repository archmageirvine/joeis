package irvine.oeis.a276;

import irvine.oeis.DirectSequence;
import irvine.oeis.a087.A087207;
import irvine.oeis.a275.A275734;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A276010 a(0) = 0, for n &gt;= 1, a(n) = A275736(n) OR a(A257684(n)), where OR is given by A003986.
 * @author Gregory Morse
 */
public class A276010 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A276010() {
    super(0, DirectSequence.create(new A087207()), new A275734());
  }
}
