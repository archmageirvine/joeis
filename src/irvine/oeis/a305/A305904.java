package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A305904 Filter sequence for all such sequences S, for which S(A091206(k)) = constant for all k &gt;= 3, where A091206 gives primes whose binary representation encodes a polynomial irreducible over GF(2).
 * @author Gregory Morse
 */
public class A305904 extends LambdaSequence {

  /** Construct the sequence. */
  public A305904() {
    this(DirectSequence.forceCreate(1, new A305816()), DirectSequence.forceCreate(1, new A305817()));
  }

  private A305904(final DirectSequence a305816, final DirectSequence a305817) {
    super(1, n ->
      (Z.valueOf(n)
        .compareTo(Z.SEVEN) < 0) ? Z.valueOf(n) : (!a305816.a(Z.valueOf(n)).isZero() ? Z.SEVEN : Z.THREE
        .add(n).subtract(a305817.a(Z.valueOf(n)))));
  }
}
