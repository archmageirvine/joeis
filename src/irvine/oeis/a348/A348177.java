package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A348177 a(n) is the number of pair of positive integers (x, y) with 1 &lt;= x &lt;= y such that sum s = x + y and product p = x * y satisfy s + p = 2^n, with n &gt; 0.
 * @author Gregory Morse
 */
public class A348177 extends LambdaSequence {

  /** Construct the sequence. */
  public A348177() {
    super(1, n -> new Q(Functions.SIGMA0.z(Z.ONE.shiftLeft(n).add(1)).subtract(2), 2).ceiling());
  }
}
