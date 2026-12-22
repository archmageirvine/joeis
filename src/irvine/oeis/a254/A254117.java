package irvine.oeis.a254;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a249.A249746;

/**
 * A254117 Permutation of natural numbers: a(n) = A254104(A249746(1+n)-1).
 * @author Gregory Morse
 */
public class A254117 extends LambdaSequence {

  /** Construct the sequence. */
  public A254117() {
    this(DirectSequence.forceCreate(1, new A249746()), DirectSequence.forceCreate(0, new A254104()));
  }

  private A254117(final DirectSequence a249746, final DirectSequence a254104) {
    super(1, n -> a254104.a(a249746.a(Z.ONE.add(n)).subtract(1)));
  }
}
