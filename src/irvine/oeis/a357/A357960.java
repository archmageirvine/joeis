package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.A005258;
import irvine.oeis.a005.A005259;

/**
 * A357960 a(n) = A005259(n-1)^5 * A005258(n)^6.
 * @author Gregory Morse
 */
public class A357960 extends LambdaSequence {

  /** Construct the sequence. */
  public A357960() {
    this(DirectSequence.forceCreate(0, new A005258()), DirectSequence.forceCreate(0, new A005259()));
  }

  private A357960(final DirectSequence a005258, final DirectSequence a005259) {
    super(1, n ->
      a005259.a(Z.valueOf(n).subtract(1)).pow(5).multiply(a005258.a(Z.valueOf(n)).pow(6)));
  }
}
