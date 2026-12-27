package irvine.oeis.a252;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A252669 a(n) is the smallest integer k such that n*k mod (n+k) = 1, or -1 if no such k exists.
 * @author Gregory Morse
 */
public class A252669 extends LambdaSequence {

  /** Construct the sequence. */
  public A252669() {
    super(1, n -> {
      // n*k is congruent to -n^2 modulo n+k.
      for (final Z d : Jaguar.factor(Z.valueOf(n).square().add(1)).divisorsSorted()) {
        if (d.compareTo(n) > 0) {
          return d.subtract(n);
        }
      }
      throw new IllegalStateException();
    });
  }
}
