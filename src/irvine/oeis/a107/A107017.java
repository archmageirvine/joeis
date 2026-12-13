package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A107017 Second largest term in Zeckendorf representation of n, a(n)=0 if n itself is a Fibonacci number.
 * @author Gregory Morse
 */
public class A107017 extends LambdaSequence {

  /** Construct the sequence. */
  public A107017() {
    super(1, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return Functions.FIBONACCI.z(word.clearBit(word.bitLength() - 1).bitLength() + 1).multiply(word.bitCount() == 1 ? 0 : 1);
    });
  }
}
