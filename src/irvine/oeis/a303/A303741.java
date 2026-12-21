package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a091.A091194;
import irvine.oeis.a231.A231086;

/**
 * A303741 Numbers k such that A(k+1) = A(k) + 2, where A() = A005101() are the abundant numbers.
 * @author Gregory Morse
 */
public class A303741 extends LambdaSequence {

  /** Construct the sequence. */
  public A303741() {
    this(DirectSequence.forceCreate(1, new A091194()), DirectSequence.forceCreate(1, new A231086()));
  }

  private A303741(final DirectSequence a091194, final DirectSequence a231086) {
    super(1, n -> a091194.a(a231086.a(Z.valueOf(n))));
  }
}
