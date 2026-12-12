package irvine.oeis.a319;

import irvine.oeis.a175.A175046;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A319407 a(n) = A175046(n)-n.
 * @author Gregory Morse
 */
public class A319407 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A319407() {
    super(1, new A175046(), (n, k) -> k.subtract(n));
  }
}
