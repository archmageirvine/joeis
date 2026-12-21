package irvine.oeis.a253;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a122.A122111;
import irvine.oeis.a243.A243505;

/**
 * A253883 Permutation of natural numbers: a(n) = A243505(A122111(n)).
 * @author Gregory Morse
 */
public class A253883 extends LambdaSequence {

  /** Construct the sequence. */
  public A253883() {
    this(DirectSequence.create(new A122111()), DirectSequence.forceCreate(1, new A243505()));
  }

  private A253883(final DirectSequence a122111, final DirectSequence a243505) {
    super(1, n -> a243505.a(a122111.a(Z.valueOf(n))));
  }
}
