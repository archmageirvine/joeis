package irvine.oeis.a298;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A298309 Triangle read by rows: T(n,m) = Sum_{i=0..n+1} C(n-i+1,i-1)*C(n-i+1,i)*C(n-i+1,m-i+1).
 * @author Gregory Morse
 */
public class A298309 extends LambdaTable {

  /** Construct the sequence. */
  public A298309() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Integers.SINGLETON.sum(0, Z.valueOf(n).add(1).longValueExact(),
        i -> Functions.BINOMIAL.z(Z.valueOf(n).subtract(i).add(1), Z.valueOf(i).subtract(1))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(i).add(1), Z.valueOf(i)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(i).add(1), Z.valueOf(k).subtract(i)
        .add(1)))));
  }
}
