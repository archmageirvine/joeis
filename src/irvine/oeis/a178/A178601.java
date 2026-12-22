package irvine.oeis.a178;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001065;

/**
 * A178601 a(n) = s(s(n)), where s(n) = sigma(n)-n = A001065(n).
 * @author Gregory Morse
 */
public class A178601 extends LambdaSequence {

  /** Construct the sequence. */
  public A178601() {
    this(DirectSequence.create(new A001065()));
  }

  private A178601(final DirectSequence a001065) {
    super(2, n -> a001065.a(a001065.a(Z.valueOf(n))));
  }
}
