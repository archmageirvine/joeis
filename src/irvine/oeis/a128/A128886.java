package irvine.oeis.a128;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a000.A000959;

/**
 * A128886 a(n) = prime(lucky(n)) - lucky(prime(n)).
 * @author Gregory Morse
 */
public class A128886 extends LambdaSequence {

  /** Construct the sequence. */
  public A128886() {
    this(DirectSequence.create(new A000040()), DirectSequence.forceCreate(1, new A000959()));
  }

  private A128886(final DirectSequence a000040, final DirectSequence a000959) {
    super(1, n -> a000040.a(a000959.a(Z.valueOf(n))).subtract(a000959.a(a000040.a(Z.valueOf(n)))));
  }
}
