package irvine.oeis.a182;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A182128 Number of iterations of the map n -&gt; (sum of the decimal digits of n)^3 before reaching the last number of the cycle.
 * @author Gregory Morse
 */
public class A182128 extends LambdaSequence {

  /** Construct the sequence. */
  public A182128() {
    super(0, n -> {
      final Set<Z> seen = new HashSet<>();
      Z k = Z.valueOf(n);
      while (seen.add(k)) {
        k = Functions.DIGIT_SUM.z(k).pow(3);
      }
      return Z.valueOf(seen.size() - 1);
    });
  }
}
