package irvine.oeis.a129;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A129510 Number of distinct differences between pairs of distinct divisors of n.
 * @author Gregory Morse
 */
public class A129510 extends LambdaSequence {

  /** Construct the sequence. */
  public A129510() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      final HashSet<Z> seen = new HashSet<>();
      for (int j = 1; j < d.length; ++j) {
        for (int k = 0; k < j; ++k) {
          seen.add(d[j].subtract(d[k]));
        }
      }
      return Z.valueOf(seen.size());
    });
  }
}
