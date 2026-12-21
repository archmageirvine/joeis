package irvine.oeis.a282;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a018.A018252;

/**
 * A282511 Numerator of the sum of the reciprocals of the first n nonprimes.
 * @author Gregory Morse
 */
public class A282511 extends LambdaSequence {

  /** Construct the sequence. */
  public A282511() {
    this(DirectSequence.forceCreate(1, new A018252()));
  }

  private A282511(final DirectSequence a018252) {
    super(1, n -> Rationals.SINGLETON.sum(1, n, k -> new Q(1, a018252.a(Z.valueOf(k)))).num());
  }
}
