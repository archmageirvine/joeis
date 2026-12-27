package irvine.oeis.a122;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;
import java.util.Arrays;

/**
 * A122191 Triangle read by rows: T(n,m) = number of positive divisors of m that are coprime to n.
 * @author Gregory Morse
 */
public class A122191 extends Triangle {

  /** Construct the sequence. */
  public A122191() {
    super(1);
  }

  @Override
  public Z compute(final int n, final int k) {
    return Z.valueOf(Arrays.stream(Jaguar.factor(k + 1L).divisorsSorted()).filter(d -> d.gcd(Z.valueOf(n + 1L)).isOne()).count());
  }
}
