package irvine.oeis.a267;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A267032 Difference between smallest integer square &gt;= 10^(2*n+1) and 10^(2*n+1).
 * @author Gregory Morse
 */
public class A267032 extends LambdaSequence {

  /** Construct the sequence. */
  public A267032() {
    super(0, n ->
      Z.valueOf(10).pow(Z.TWO.multiply(n).add(1)).sqrt().add(1).pow(2).subtract(Z.valueOf(10).pow(Z.TWO
        .multiply(n).add(1))));
  }
}
