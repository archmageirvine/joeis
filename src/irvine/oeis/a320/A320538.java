package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A320538 Assuming the truth of the Collatz conjecture, a(n) is the number of divisors of n appearing in the Collatz trajectory of n.
 * @author Gregory Morse
 */
public class A320538 extends LambdaSequence {

  /** Construct the sequence. */
  public A320538() {
    super(1, n -> {
      final Z t = Z.valueOf(n);
      Z k = t;
      long count = 1;
      while (!k.isOne()) {
        k = Functions.COLLATZ.z(k);
        if (t.mod(k).isZero()) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
