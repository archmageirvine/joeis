package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A360617 Half the number of prime factors of n (counted with multiplicity, A001222), rounded up.
 * @author Gregory Morse
 */
public class A360617 extends LambdaSequence {

  /** Construct the sequence. */
  public A360617() {
    super(1, n -> new Q(Functions.BIG_OMEGA.z(Z.valueOf(n)), 2).ceiling());
  }
}
