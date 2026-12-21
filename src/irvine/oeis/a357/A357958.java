package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.A005258;
import irvine.oeis.a005.A005259;

/**
 * A357958 a(n) = 5*A005259(n) + 14*A005258(n-1).
 * @author Gregory Morse
 */
public class A357958 extends LambdaSequence {

  /** Construct the sequence. */
  public A357958() {
    this(DirectSequence.forceCreate(0, new A005258()), DirectSequence.forceCreate(0, new A005259()));
  }

  private A357958(final DirectSequence a005258, final DirectSequence a005259) {
    super(1, n ->
      a005259.a(Z.valueOf(n)).multiply(5).add(a005258.a(Z.valueOf(n).subtract(1)).multiply(14)));
  }
}
