package irvine.oeis.a280;

import irvine.oeis.a003.A003961;
import irvine.oeis.a250.A250469;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A280704 a(n) = A250469(n) / A280702(n) = A250469(n) / gcd(A003961(n),A250469(n)).
 * @author Gregory Morse
 */
public class A280704 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A280704() {
    this(new A003961());
  }

  private A280704(final A003961 ordinary) {
    super(new A250469(), (n, v) -> v.divide(ordinary.a(n).gcd(v)));
  }
}
