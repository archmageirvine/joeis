package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A333913 Numbers k such that lambda(k) is not the sum of 3 squares, where lambda is the Carmichael lambda function (A002322).
 * @author Gregory Morse
 */
public class A333913 extends FilterSequence {

  /** Construct the sequence. */
  public A333913() {
    super(new A000027(), n -> {
      final Z lambda = Functions.CARMICHAEL_LAMBDA.z(n);
      // Legendre's three-square theorem: lambda = 4^a * (8*b + 7).
      return (lambda.shiftRight(lambda.getLowestSetBit() & ~1).intValue() & 7) == 7;
    });
  }
}
