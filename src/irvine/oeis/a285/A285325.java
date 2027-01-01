package irvine.oeis.a285;

import irvine.oeis.a048.A048675;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A285325 Square array A(n,k) = A048675(A285321(n,k)), read by descending antidiagonals: A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * @author Gregory Morse
 */
public class A285325 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A285325() {
    super(1, new A048675(), new A285321());
  }
}
