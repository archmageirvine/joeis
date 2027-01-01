package irvine.oeis.a235;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A235875 The number of integers that are smaller than n and whose array of divisors begins like the array of divisors of n.
 * @author Gregory Morse
 */
public class A235875 extends LambdaSequence {

  /** Construct the sequence. */
  public A235875() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Z lcm = Z.ONE;
      long count = 0;
      for (int k = 0; k < d.length - 1; ++k) {
        lcm = lcm.lcm(d[k]);
        if (lcm.equals(d[k])) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
