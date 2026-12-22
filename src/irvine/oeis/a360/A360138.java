package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a026.A026430;
import irvine.oeis.a356.A356133;

/**
 * A360138 a(n) = 1 +  A026430(A356133(n)).
 * @author Gregory Morse
 */
public class A360138 extends LambdaSequence {

  /** Construct the sequence. */
  public A360138() {
    this(DirectSequence.forceCreate(0, new A026430()), DirectSequence.forceCreate(1, new A356133()));
  }

  private A360138(final DirectSequence a026430, final DirectSequence a356133) {
    super(1, n -> a026430.a(a356133.a(Z.valueOf(n))).add(1));
  }
}
