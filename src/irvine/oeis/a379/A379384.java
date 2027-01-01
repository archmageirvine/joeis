package irvine.oeis.a379;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A379384 Sum of the divisors of n except the "e" divisors described in A005279.
 * @author Gregory Morse
 */
public class A379384 extends LambdaSequence {

  /** Construct the sequence. */
  public A379384() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Z sum = Z.ONE;
      for (int k = 1; k < d.length; ++k) {
        if (d[k].compareTo(d[k - 1].multiply2()) >= 0) {
          sum = sum.add(d[k]);
        }
      }
      return sum;
    });
  }
}
