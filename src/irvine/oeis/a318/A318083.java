package irvine.oeis.a318;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A318083 Numbers m such that sigma(sigma(m))/sigma(m) &lt;= sigma(m)/m.
 * @author Gregory Morse
 */
public class A318083 extends FilterSequence {

  /** Construct the sequence. */
  public A318083() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(Functions.SIGMA.z(1, Functions.SIGMA.z(1, n)), Functions.SIGMA.z(1, n))
        .compareTo(new Q(Functions.SIGMA.z(1, n), n)) <= 0);
  }
}
