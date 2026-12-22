package irvine.oeis.a164;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A164652 Triangle read by rows: Hultman numbers: a(n,k) is the number of permutations of n elements whose cycle graph (as defined by Bafna and Pevzner) contains k cycles for n &gt;= 0 and 1 &lt;= k &lt;= n+1.
 * @author Gregory Morse
 */
public class A164652 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A164652() {
    super(0, 0, 1, (n, k) -> {
      final Q value = Z.valueOf(n).subtract(k).isOdd() ? new Q(Functions.STIRLING1.z(Z.valueOf(n).add(2),
        Z.valueOf(k)).abs(), Functions.BINOMIAL.z(Z.valueOf(n).add(2),
        Z.valueOf(2))) : new Q(Z.valueOf(0));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
