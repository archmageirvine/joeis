package irvine.oeis.a393;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A393352 Number of circular parking functions of length n avoiding the patterns 123 and 132.
 * @author Gregory Morse
 */
public class A393352 extends LambdaSequence {

  /** Construct the sequence. */
  public A393352() {
    super(0, n -> {
      final Q value = new Q(Integers.SINGLETON.sum(1, n, i -> Z.valueOf(2).pow(Functions.GCD.z(Z.valueOf(i),
        Z.valueOf(n)))), 2).subtract(Z.valueOf(n).subtract(1));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
