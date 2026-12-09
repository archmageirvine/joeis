package irvine.oeis.a301;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a061.A061670;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A301630 a(n) = distance of n-th prime to nearest prime power p^k, k=0 and k &gt;= 2 (A025475).
 * @author Gregory Morse
 */
public class A301630 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A301630() {
    super(1, DirectSequence.forceCreate(1, new A061670()), new A000040());
  }
}
