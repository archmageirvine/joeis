package irvine.oeis.a332;

import irvine.oeis.DirectSequence;
import irvine.oeis.a061.A061395;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A332899 a(1) = 0, and for n &gt; 2, a(n) = a(A332893(n)) + A000035(n).
 * @author Gregory Morse
 */
public class A332899 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A332899() {
    super(1, DirectSequence.create(new A061395()), new A332808());
  }
}
