package irvine.oeis.a340;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340740 a(n) is the sum of all the remainders when n is divided by positive integers less than n/2 and coprime to n.
 * @author Gregory Morse
 */
public class A340740 extends LambdaSequence {

  /** Construct the sequence. */
  public A340740() {
    super(1, n ->
      Integers.SINGLETON.sum(1, new Q(n, 2).floor().longValueExact(), i -> Functions.GCD.z(Z.valueOf(i),
        Z.valueOf(n)).equals(Z.ONE) ? Z.valueOf(n).mod(Z.valueOf(i)) : Z.ZERO));
  }
}
