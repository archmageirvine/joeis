package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A236747 Number of 0 &lt;= k &lt;= sqrt(n) such that n-k and n+k are both prime.
 * @author Gregory Morse
 */
public class A236747 extends LambdaSequence {

  /** Construct the sequence. */
  public A236747() {
    super(1, n ->
      Integers.SINGLETON.sum(0, Functions.SQRT.z(n).longValueExact(), k -> (Z.valueOf(n)
        .subtract(k).isProbablePrime() && Z.valueOf(n).add(k).isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
