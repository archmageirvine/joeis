package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a064.A064989;

/**
 * A353459 Sum of A353457 and its Dirichlet inverse.
 * @author Gregory Morse
 */
public class A353459 extends LambdaSequence {

  /** Construct the sequence. */
  public A353459() {
    this(DirectSequence.create(new A064989()), DirectSequence.create(new A353457()));
  }

  private A353459(final DirectSequence a064989, final DirectSequence a353457) {
    super(1, n -> a353457.a(Z.valueOf(n)).add(a353457.a(a064989.a(Z.valueOf(n)))));
  }
}
