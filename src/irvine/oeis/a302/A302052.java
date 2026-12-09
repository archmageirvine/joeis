package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A302052 Characteristic function for A302053; an analog of A010052 (char. fun of squares) for the nonstandard factorization based on the sieve of Eratosthenes (A083221).
 * factorization based on the sieve of Eratosthenes (A083221).
 * @author Gregory Morse
 */
public class A302052 extends LambdaSequence {

  /** Construct the sequence. */
  public A302052() {
    this(new EratosthenesFactorization());
  }

  private A302052(final EratosthenesFactorization model) {
    super(0, n -> n == 0 || model.factors(Z.valueOf(n)).isSquare() ? Z.ONE : Z.ZERO);
  }
}
