package irvine.oeis.a182;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A182129 Number of iterations of the orbit n -&gt; (sum of the decimal digits of n)^n starting with n, needed to stabilize.
 * @author Gregory Morse
 */
public class A182129 extends LambdaSequence {

  /** Construct the sequence. */
  public A182129() {
    super(1, n -> {
      final Set<Z> seen = new HashSet<>();
      Z k = Z.valueOf(n);
      while (seen.add(k)) {
        k = Functions.DIGIT_SUM.z(k).pow(n);
      }
      return Z.valueOf(seen.size() - 1);
    });
  }
}
