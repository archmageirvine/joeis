package irvine.oeis.a249;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A249066 a(n) is the number of new prime distinct divisors of n^2+1 not already present in m^2+1 for all m &lt; n.
 * @author Gregory Morse
 */
public class A249066 extends LambdaSequence {

  /** Construct the sequence. */
  public A249066() {
    super(1, n -> {
      long count = 0;
      for (final Z p : Jaguar.factor(Z.valueOf(n).square().add(1)).toZArray()) {
        // The two roots modulo p are n and -n.
        if (p.compareTo(Z.valueOf(n).multiply2()) >= 0) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
