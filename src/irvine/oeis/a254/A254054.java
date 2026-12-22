package irvine.oeis.a254;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a048.A048673;

/**
 * A254054 Permutation of natural numbers: a(n) = A254052(A048673(n)).
 * @author Gregory Morse
 */
public class A254054 extends LambdaSequence {

  /** Construct the sequence. */
  public A254054() {
    this(DirectSequence.create(new A048673()), DirectSequence.forceCreate(1, new A254052()));
  }

  private A254054(final DirectSequence a048673, final DirectSequence a254052) {
    super(1, n -> a254052.a(a048673.a(Z.valueOf(n))));
  }
}
