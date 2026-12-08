package irvine.oeis.a361;

import irvine.oeis.a087.A087207;
import irvine.oeis.a359.A359804;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A361643 The binary expansion of a(n) specifies which primes divide A359804(n).
 * @author Gregory Morse
 */
public class A361643 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A361643() {
    super(1, new A359804(), new A087207()::a);
  }
}
