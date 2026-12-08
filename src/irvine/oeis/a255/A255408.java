package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesSieveArray;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A255408 Permutation of natural numbers: a(n) = A083221(A255128(n)).
 * @author Gregory Morse
 */
public class A255408 extends LambdaSequence {

  /** Construct the sequence. */
  public A255408() {
    this(new LudicSieve(), new EratosthenesSieveArray());
  }

  private A255408(final LudicSieve ludic, final EratosthenesSieveArray eratosthenes) {
    super(1, n -> {
      final Z[] rc = ludic.position(Z.valueOf(n));
      return n == 1 ? Z.ONE : eratosthenes.a(rc[0].intValueExact(), rc[1].intValueExact());
    });
  }
}
