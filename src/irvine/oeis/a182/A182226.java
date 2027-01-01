package irvine.oeis.a182;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a005.A005101;

/**
 * A182226 Abundant numbers m (in A005101) whose sum of divisors less than their abundance A033880(m) does not exceed A033880(m).
 * @author Gregory Morse
 */
public class A182226 extends A005101 {

  private final A182227 mSum = new A182227();

  @Override
  public Z next() {
    Z n;
    do {
      n = super.next();
    } while (mSum.next().compareTo(Functions.SIGMA1.z(n).subtract(n.multiply2())) > 0);
    return n;
  }
}
