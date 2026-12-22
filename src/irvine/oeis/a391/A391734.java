package irvine.oeis.a391;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a002.A002110;
import irvine.oeis.a079.A079276;

/**
 * A391734 Right edge of triangle A240673: a(n) = A002110(n-1) * A079276(n).
 * @author Gregory Morse
 */
public class A391734 extends LambdaSequence {

  /** Construct the sequence. */
  public A391734() {
    this(DirectSequence.create(new A002110()), DirectSequence.forceCreate(1, new A079276()));
  }

  private A391734(final DirectSequence a002110, final DirectSequence a079276) {
    super(1, n -> a002110.a(Z.valueOf(n).subtract(1)).multiply(a079276.a(Z.valueOf(n))));
  }
}
