package irvine.oeis.a206;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a064.A064413;

/**
 * A206035 a(n) = floor(10*(A064413(n) - n)/n).
 * @author Gregory Morse
 */
public class A206035 extends LambdaSequence {

  /** Construct the sequence. */
  public A206035() {
    this(DirectSequence.forceCreate(1, new A064413()));
  }

  private A206035(final DirectSequence a064413) {
    super(1, n -> new Q(a064413.a(Z.valueOf(n)).subtract(n).multiply(10), n).floor());
  }
}
