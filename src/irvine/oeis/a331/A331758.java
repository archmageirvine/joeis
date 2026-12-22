package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A331758 A331757(n)/2.
 * @author Gregory Morse
 */
public class A331758 extends LambdaSequence {

  /** Construct the sequence. */
  public A331758() {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(n).pow(2).add(Z.valueOf(4).multiply(n)).add(1).add(Integers.SINGLETON.sum(1, n,
        i -> Integers.SINGLETON.sum(1, n, j -> (Functions.GCD.z(Z.valueOf(i),
        Z.valueOf(j)).equals(Z.valueOf(1)) ? Z.ONE : Z.ZERO).multiply(2)
        .subtract(Functions.GCD.z(Z.valueOf(i), Z.valueOf(j)).equals(Z.valueOf(2)) ? Z.ONE : Z.ZERO)
        .multiply(Z.valueOf(n).add(1).subtract(i)).multiply(Z.valueOf(n).add(1).subtract(j))))), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
