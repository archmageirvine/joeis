package irvine.oeis.a277;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000035;
import irvine.oeis.a002.A002828;

/**
 * A277192 Number of integers k in range [n^2, ((n+1)^2)-1] for which the least number of squares that add up to k (A002828) is even.
 * @author Gregory Morse
 */
public class A277192 extends LambdaSequence {

  /** Construct the sequence. */
  public A277192() {
    this(DirectSequence.create(new A000035()), DirectSequence.forceCreate(0, new A002828()));
  }

  private A277192(final DirectSequence a000035, final DirectSequence a002828) {
    super(0, n ->
      Integers.SINGLETON.sum(Z.valueOf(n).square().longValueExact(), Z.valueOf(n).add(1).square()
        .subtract(1).longValueExact(), i -> Z.ONE.subtract(a000035.a(a002828.a(Z.valueOf(i))))));
  }
}
