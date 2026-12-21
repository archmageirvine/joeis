package irvine.oeis.a246;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a064.A064216;

/**
 * A246268 Permutation of natural numbers: a(n) = A246264(A064216(2*n)).
 * @author Gregory Morse
 */
public class A246268 extends LambdaSequence {

  /** Construct the sequence. */
  public A246268() {
    this(DirectSequence.forceCreate(1, new A064216()), DirectSequence.forceCreate(0, new A246264()));
  }

  private A246268(final DirectSequence a064216, final DirectSequence a246264) {
    super(1, n -> a246264.a(a064216.a(Z.TWO.multiply(n))));
  }
}
