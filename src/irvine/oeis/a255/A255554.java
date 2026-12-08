package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesSieveArray;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;

/**
 * A255554 Permutation of natural numbers: a(n) = A083221(A255552(n)).
 * @author Gregory Morse
 */
public class A255554 extends LambdaSequence {

  /** Construct the sequence. */
  public A255554() {
    this(new LuckySieve(), new EratosthenesSieveArray());
  }

  private A255554(final LuckySieve sieve, final EratosthenesSieveArray eratosthenes) {
    super(1, n -> {
      final Z[] rc = sieve.shiftedPosition(Z.valueOf(n));
      return n == 1 ? Z.ONE : eratosthenes.a(rc[0].intValueExact(), rc[1].intValueExact());
    });
  }
}
