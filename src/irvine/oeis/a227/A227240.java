package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A227240 Numbers k such that sigma(k) divides sigma(2*k) and sigma(2*k + 1).
 * @author Gregory Morse
 */
public class A227240 extends FilterSequence {

  /** Construct the sequence. */
  public A227240() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(Functions.SIGMA.z(1, n.multiply(2)), Functions.SIGMA.z(1,
        n)).isInteger() && new Q(Functions.SIGMA.z(1, n.multiply(2).add(1)), Functions.SIGMA.z(1,
        n)).isInteger());
  }
}
