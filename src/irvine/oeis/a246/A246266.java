package irvine.oeis.a246;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a064.A064216;

/**
 * A246266 Permutation of natural numbers: a(n) = A246262(A064216((2*n)-1)).
 * @author Gregory Morse
 */
public class A246266 extends LambdaSequence {

  /** Construct the sequence. */
  public A246266() {
    this(DirectSequence.forceCreate(1, new A064216()), DirectSequence.forceCreate(0, new A246262()));
  }

  private A246266(final DirectSequence a064216, final DirectSequence a246262) {
    super(1, n -> a246262.a(a064216.a(Z.TWO.multiply(n).subtract(1))));
  }
}
