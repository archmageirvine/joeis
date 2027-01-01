package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a001.A001358;

/**
 * A176543 Numbers k such that semiprime(k)/sum of digits of semiprime(k) is prime.
 * @author Gregory Morse
 */
public class A176543 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A176543() {
    super(1, 1, new A001358(), n -> {
      final Z[] qr = n.divideAndRemainder(Functions.DIGIT_SUM.z(n));
      return qr[1].isZero() && qr[0].isProbablePrime();
    });
  }
}
