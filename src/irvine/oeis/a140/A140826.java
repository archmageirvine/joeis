package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A140826 Arithmetic nondivisor means.
 * @author Gregory Morse
 */
public class A140826 extends FilterSequence {

  /** Construct the sequence. */
  public A140826() {
    super(1, new LambdaSequence(3, Z::valueOf), n ->
      new Q(n.square().add(n).subtract(Functions.SIGMA.z(1, n).multiply(2)), n.multiply(2)
        .subtract(Functions.SIGMA.z(0, n).multiply(2))).isInteger());
  }
}
