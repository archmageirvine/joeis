package irvine.oeis.a094;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001223;
import irvine.oeis.a036.A036263;

/**
 * A094900 a(n) = floor( prime(n-1)*A036263(n-2)/ A001223(n-1)).
 * @author Gregory Morse
 */
public class A094900 extends LambdaSequence {

  /** Construct the sequence. */
  public A094900() {
    this(DirectSequence.create(new A001223()), DirectSequence.forceCreate(1, new A036263()));
  }

  private A094900(final DirectSequence a001223, final DirectSequence a036263) {
    super(3, n ->
      new Q(Functions.PRIME.z(Z.valueOf(n).subtract(1)).multiply(a036263.a(Z.valueOf(n).subtract(2))),
        a001223.a(Z.valueOf(n).subtract(1))).floor());
  }
}
