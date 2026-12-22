package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a007.A007310;
import irvine.oeis.a118.A118306;
import irvine.oeis.a126.A126760;

/**
 * A277911 Self-inverse permutation of natural numbers induced when A118306 is restricted to A007310.
 * @author Gregory Morse
 */
public class A277911 extends LambdaSequence {

  /** Construct the sequence. */
  public A277911() {
    this(DirectSequence.create(new A007310()), DirectSequence.create(new A118306()), DirectSequence.forceCreate(0, new A126760()));
  }

  private A277911(final DirectSequence a007310, final DirectSequence a118306, final DirectSequence a126760) {
    super(1, n -> a126760.a(a118306.a(a007310.a(Z.valueOf(n)))));
  }
}
