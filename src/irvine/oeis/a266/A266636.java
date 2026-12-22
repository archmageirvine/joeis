package irvine.oeis.a266;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a007.A007310;
import irvine.oeis.a126.A126760;
import irvine.oeis.a264.A264966;

/**
 * A266636 Permutation of natural numbers: a(n) = A126760(A264966(A007310(n))).
 * @author Gregory Morse
 */
public class A266636 extends LambdaSequence {

  /** Construct the sequence. */
  public A266636() {
    this(DirectSequence.create(new A007310()), DirectSequence.forceCreate(0, new A126760()), DirectSequence.forceCreate(0, new A264966()));
  }

  private A266636(final DirectSequence a007310, final DirectSequence a126760, final DirectSequence a264966) {
    super(1, n -> a126760.a(a264966.a(a007310.a(Z.valueOf(n)))));
  }
}
