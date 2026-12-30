package irvine.oeis.a390;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A390599 Smallest number obtained by concatenating a permutation of the divisors of n.
 * @author Gregory Morse
 */
public class A390599 extends LambdaSequence {

  /** Construct the sequence. */
  public A390599() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisors();
      final String[] parts = new String[d.length];
      for (int k = 0; k < d.length; ++k) {
        parts[k] = d[k].toString();
      }
      Arrays.sort(parts, (x, y) -> (x + y).compareTo(y + x));
      return new Z(String.join("", parts));
    });
  }
}
