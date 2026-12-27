package irvine.oeis.a277;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a072.A072401;

/**
 * A277194 Number of integers k in range [n^2, ((n+1)^2)-1] for which 4 = the least number of squares that add up to k (A002828).
 * @author Gregory Morse
 */
public class A277194 extends LambdaSequence {

  /** Construct the sequence. */
  public A277194() {
    this(DirectSequence.forceCreate(0, new A072401()));
  }

  private A277194(final DirectSequence a072401) {
    super(0, n ->
      Integers.SINGLETON.sum(Z.valueOf(n).square().longValueExact(), Z.valueOf(n).add(1).square()
        .subtract(1).longValueExact(), i -> a072401.a(Z.valueOf(i))));
  }
}
