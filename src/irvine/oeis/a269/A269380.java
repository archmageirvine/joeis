package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A269380 a(1) = 1, after which, for odd numbers: a(n) = A260739(n)-th number k for which A260738(k) = A260738(n)-1, and for even numbers: a(n) = a(n/2).
 * A260738(n)-1, and for even numbers: a(n) = a(n/2).
 * @author Gregory Morse
 */
public class A269380 extends LambdaSequence {

  /** Construct the sequence. */
  public A269380() {
    this(new LudicSieve());
  }

  private A269380(final LudicSieve sieve) {
    super(1, n -> {
      final Z value = Z.valueOf(n);
      return sieve.shift(value.shiftRight(value.getLowestSetBit()), -1);
    });
  }
}
