package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a026.A026430;

/**
 * A360136 a(n) = 1 + A026430(A026430(n)).
 * @author Gregory Morse
 */
public class A360136 extends LambdaSequence {

  /** Construct the sequence. */
  public A360136() {
    this(DirectSequence.forceCreate(0, new A026430()));
  }

  private A360136(final DirectSequence a026430) {
    super(1, n -> a026430.a(a026430.a(Z.valueOf(n))).add(1));
  }
}
