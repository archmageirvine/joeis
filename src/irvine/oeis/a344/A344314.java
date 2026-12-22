package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A344314 Number k such that k and k+1 have the same number of nonunitary divisors (A048105).
 * @author Gregory Morse
 */
public class A344314 extends FilterSequence {

  /** Construct the sequence. */
  public A344314() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(Functions.SIGMA.z(0, n)).subtract(new Q(Z.valueOf(2))
        .pow(Functions.OMEGA.z(n).longValueExact())).equals(new Q(Functions.SIGMA.z(0, n.add(1)))
        .subtract(new Q(Z.valueOf(2)).pow(Functions.OMEGA.z(n.add(1)).longValueExact()))));
  }
}
