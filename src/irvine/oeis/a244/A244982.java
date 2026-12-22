package irvine.oeis.a244;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a122.A122111;
import irvine.oeis.a243.A243285;

/**
 * A244982 Permutation of natural numbers: a(n) = A243285(A122111(2*n)).
 * @author Gregory Morse
 */
public class A244982 extends LambdaSequence {

  /** Construct the sequence. */
  public A244982() {
    this(DirectSequence.create(new A122111()), DirectSequence.forceCreate(1, new A243285()));
  }

  private A244982(final DirectSequence a122111, final DirectSequence a243285) {
    super(1, n -> a243285.a(a122111.a(Z.TWO.multiply(n))));
  }
}
