package irvine.oeis.a268;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A268864 Number of integers of the form n*k whose digits sum up to n where 0 &lt;= k &lt;= n^2.
 * @author Gregory Morse
 */
public class A268864 extends LambdaSequence {

  /** Construct the sequence. */
  public A268864() {
    super(0, n ->
      Integers.SINGLETON.sum(0, Z.valueOf(n).square().longValueExact(), k -> Functions.DIGIT_SUM.z(10,
        Z.valueOf(k).multiply(n)).equals(Z.valueOf(n)) ? Z.ONE : Z.ZERO));
  }
}
