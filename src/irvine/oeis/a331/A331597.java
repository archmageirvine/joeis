package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a007.A007947;

/**
 * A331597 a(n) = A007947(A331595(n)).
 * @author Gregory Morse
 */
public class A331597 extends LambdaSequence {

  /** Construct the sequence. */
  public A331597() {
    this(DirectSequence.create(new A007947()), DirectSequence.create(new A331595()));
  }

  private A331597(final DirectSequence a007947, final DirectSequence a331595) {
    super(1, n -> a007947.a(a331595.a(Z.valueOf(n))));
  }
}
