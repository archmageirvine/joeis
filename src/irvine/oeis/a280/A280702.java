package irvine.oeis.a280;

import irvine.oeis.a003.A003961;
import irvine.oeis.a250.A250469;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A280702 a(n) = gcd(A003961(n), A250469(n)).
 * @author Gregory Morse
 */
public class A280702 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A280702() {
    this(new A003961());
  }

  private A280702(final A003961 ordinary) {
    super(new A250469(), (n, v) -> ordinary.a(n).gcd(v));
  }
}
