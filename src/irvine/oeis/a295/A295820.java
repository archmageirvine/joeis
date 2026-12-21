package irvine.oeis.a295;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A295820 Number of nonnegative solutions to (x,y) = 1 and x^2 + y^2 &lt;= n.
 * @author Gregory Morse
 */
public class A295820 extends LambdaSequence {

  /** Construct the sequence. */
  public A295820() {
    super(0, n ->
      Integers.SINGLETON.sum(0, Functions.SQRT.z(n).longValueExact(), i -> Integers.SINGLETON.sum(0,
        Functions.SQRT.z(Z.valueOf(n).subtract(Z.valueOf(i).pow(2))).longValueExact(),
        j -> Functions.GCD.z(Z.valueOf(i), Z.valueOf(j)).equals(Z.ONE) ? Z.ONE : Z.ZERO)));
  }
}
