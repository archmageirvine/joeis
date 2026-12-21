package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a106.A106836;

/**
 * A255058 Branching degree of node n in the trunk of number-of-runs beanstalk: a(n) = A106836(1+A255057(n)).
 * @author Gregory Morse
 */
public class A255058 extends LambdaSequence {

  /** Construct the sequence. */
  public A255058() {
    this(DirectSequence.forceCreate(1, new A106836()), DirectSequence.forceCreate(0, new A255057()));
  }

  private A255058(final DirectSequence a106836, final DirectSequence a255057) {
    super(0, n -> a106836.a(a255057.a(Z.valueOf(n)).add(1)));
  }
}
