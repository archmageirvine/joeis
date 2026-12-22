package irvine.oeis.a156;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a002.A002485;
import irvine.oeis.a002.A002486;

/**
 * A156020 Denominators in an infinite sum for Pi.
 * @author Gregory Morse
 */
public class A156020 extends LambdaSequence {

  /** Construct the sequence. */
  public A156020() {
    this(DirectSequence.forceCreate(0, new A002485()), DirectSequence.forceCreate(0, new A002486()));
  }

  private A156020(final DirectSequence a002485, final DirectSequence a002486) {
    super(1, n ->
      Z.valueOf(n).equals(Z.ONE) ? Z.ONE : new Q(a002485.a(Z.TWO.multiply(n)), a002486.a(Z.TWO
        .multiply(n))).subtract(new Q(a002485.a(Z.TWO.multiply(n).subtract(2)), a002486.a(Z.TWO
        .multiply(n).subtract(2)))).den());
  }
}
