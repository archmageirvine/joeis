package irvine.oeis.a337;

import irvine.oeis.a005.A005940;
import irvine.oeis.a064.A064989;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A337375 a(n) = A330749(A005940(1+n)).
 * @author Gregory Morse
 */
public class A337375 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A337375() {
    this(new A064989());
  }

  private A337375(final A064989 previous) {
    super(0, new A005940(), v -> v.gcd(previous.a(v)));
  }
}
