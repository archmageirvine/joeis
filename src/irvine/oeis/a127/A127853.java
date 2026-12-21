package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A127853 Numbers n such that A118680(n) = 1.
 * @author Gregory Morse
 */
public class A127853 extends FilterSequence {

  /** Construct the sequence. */
  public A127853() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(Z.valueOf(1)).add(new Q(n.multiply(n.add(1)), 2))
        .divide(Functions.FACTORIAL.z(n)).num().equals(Z.valueOf(1)));
  }
}
