package irvine.oeis.a332;

import irvine.oeis.DirectSequence;
import irvine.oeis.a252.A252464;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A332894 a(1) = 0, a(2n) = 1 + a(n), a(2n+1) = 1 + a(A332819(2n+1)); also binary width of terms of A332816.
 * @author Gregory Morse
 */
public class A332894 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A332894() {
    super(1, DirectSequence.create(new A252464()), new A332808());
  }
}
