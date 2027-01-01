package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A358693 Numbers k such that k / (sum of digits of k) is the square of a prime.
 * @author Gregory Morse
 */
public class A358693 extends FilterSequence {

  /** Construct the sequence. */
  public A358693() {
    super(1, new A000027(), k -> {
      final Z[] qr = k.divideAndRemainder(Functions.DIGIT_SUM.z(k));
      return qr[1].isZero() && qr[0].isSquare() && qr[0].sqrt().isProbablePrime();
    });
  }
}
