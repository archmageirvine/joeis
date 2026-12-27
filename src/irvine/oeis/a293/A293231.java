package irvine.oeis.a293;

import irvine.oeis.DirectSequence;
import irvine.oeis.a019.A019565;
import irvine.oeis.a193.A193231;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A293231 a(n) = Product_{d|n, d&lt;n} A019565(A193231(d)).
 * @author Gregory Morse
 */
public class A293231 extends A293216 {

  /** Construct the sequence. */
  public A293231() {
    super(DirectSequence.create(new DirectTransformSequence(0, new A019565(), new A193231())));
  }
}
