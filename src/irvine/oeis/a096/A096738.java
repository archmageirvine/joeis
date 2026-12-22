package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A096738 Numbers n such that A096736(n) = (n*tau(n)-1)/(tau(n)-1).
 * @author Gregory Morse
 */
public class A096738 extends FilterSequence {

  /** Construct the sequence. */
  public A096738() {
    super(1, new LambdaSequence(2, Z::valueOf), n ->
      new Q(n.multiply(Functions.SIGMA.z(0, n)).subtract(1), Functions.SIGMA.z(0, n)
        .subtract(1)).equals(new Q(new Q(n.multiply(Functions.SIGMA.z(0, n)).subtract(1),
        Functions.SIGMA.z(0, n).subtract(1)).floor())));
  }
}
