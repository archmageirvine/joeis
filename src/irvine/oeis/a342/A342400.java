package irvine.oeis.a342;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A342400 a(n) is the number of distinct sums of distinct unitary divisors of n.
 * @author Gregory Morse
 */
public class A342400 extends LambdaSequence {

  /** Construct the sequence. */
  public A342400() {
    super(1, n -> {
      Z bits = Z.ONE;
      for (final Z d : Jaguar.factor(n).makeUnitary().divisors()) {
        bits = bits.or(bits.shiftLeft(d.intValueExact()));
      }
      return Z.valueOf(bits.bitCount() - 1);
    });
  }
}
