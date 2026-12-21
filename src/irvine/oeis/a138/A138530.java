package irvine.oeis.a138;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A138530 Triangle read by rows: T(n,k) = sum of digits of n in base k representation, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A138530 extends LambdaTable {

  /** Construct the sequence. */
  public A138530() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) ->
      Z.valueOf(k).equals(Z.ONE) ? Z.valueOf(n) : Functions.DIGIT_SUM.z(k, Z.valueOf(n)));
  }
}
