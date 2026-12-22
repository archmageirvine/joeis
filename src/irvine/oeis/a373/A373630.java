package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a001.A001358;
import irvine.oeis.a072.A072000;

/**
 * A373630 a(n) is the n-th semiprime after the n-th prime.
 * @author Gregory Morse
 */
public class A373630 extends LambdaSequence {

  /** Construct the sequence. */
  public A373630() {
    this(DirectSequence.create(new A000040()), DirectSequence.forceCreate(1, new A001358()), DirectSequence.forceCreate(1, new A072000()));
  }

  private A373630(final DirectSequence a000040, final DirectSequence a001358, final DirectSequence a072000) {
    super(1, n -> a001358.a(a072000.a(a000040.a(Z.valueOf(n))).add(n)));
  }
}
