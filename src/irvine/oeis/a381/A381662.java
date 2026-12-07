package irvine.oeis.a381;

import irvine.oeis.DirectSequence;
import irvine.oeis.a378.A378684;
import irvine.oeis.a380.A380200;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A381662 a(n) = A378684(A380200(n)).
 * @author Gregory Morse
 */
public class A381662 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A381662() {
    super(1, DirectSequence.create(new A378684()), new A380200());
  }
}
