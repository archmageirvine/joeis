package irvine.oeis.a196;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A196126 Let A = {(x,y): x, y positive  natural numbers and y &lt;= x &lt;= y^2}. a(n) is the cardinality of the subset {(x,y) in A such that x &lt;= n}.
 * @author Gregory Morse
 */
public class A196126 extends LambdaSequence {

  /** Construct the sequence. */
  public A196126() {
    super(1, n -> {
      final Z u = Functions.SQRT.z(n);
      final Q value = new Q(u.multiply(u.square().add(2)), 3).add(new Q(Z.valueOf(n).subtract(u).multiply(Z.valueOf(n)
        .subtract(u).add(1)), 2));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
