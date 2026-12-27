package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A242224 Triangular array T read by rows, T(n, k) = n*k*(gcd(n,k)+2)/gcd(n,k)^2.
 * @author Gregory Morse
 */
public class A242224 extends LambdaTable {

  /** Construct the sequence. */
  public A242224() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> {
      final Q value = new Q(Z.valueOf(n).multiply(k).multiply(Functions.GCD.z(Z.valueOf(n), Z.valueOf(k)).add(2)),
        Functions.GCD.z(Z.valueOf(n), Z.valueOf(k)).square());
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
