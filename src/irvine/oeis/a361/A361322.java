package irvine.oeis.a361;

import irvine.oeis.a087.A087207;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A361322 The binary expansion of a(n) specifies which primes divide A361321(n).
 * @author Gregory Morse
 */
public class A361322 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A361322() {
    super(1, new A361321(), new A087207()::a);
  }
}
