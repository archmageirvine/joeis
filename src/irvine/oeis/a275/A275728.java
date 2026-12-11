package irvine.oeis.a275;

import irvine.oeis.DirectSequence;
import irvine.oeis.a048.A048675;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A275728 a(0) = 0, for n &gt;= 1, a(n) = A275736(n) + a(A257684(n)); a(n) = A048675(A275734(n)).
 * @author Gregory Morse
 */
public class A275728 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A275728() {
    super(0, DirectSequence.create(new A048675()), new A275734());
  }
}
