package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A355011 Array read by ascending antidiagonals: T(n, k) is the number of self-conjugate n-core partitions with k corners.
 * @author Gregory Morse
 */
public class A355011 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A355011() {
    super(2, 2, 1, 1, (n, k) ->
      Integers.SINGLETON.sum(1, Z.valueOf(k).min(new Q(n, 2).floor()).longValueExact(),
        i -> Functions.BINOMIAL.z(new Q(Z.valueOf(k).subtract(1), 2).floor(), new Q(Z.valueOf(i)
        .subtract(1), 2).floor()).multiply(Functions.BINOMIAL.z(new Q(k, 2).floor(), new Q(i,
        2).floor())).multiply(Functions.BINOMIAL.z(new Q(n, 2).floor().add(k).subtract(i),
        Z.valueOf(k)))));
  }
}
