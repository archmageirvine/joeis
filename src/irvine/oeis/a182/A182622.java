package irvine.oeis.a182;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A182622 a(n) is the number whose binary representation is the concatenation of the divisors of n written in base 2.
 * @author Gregory Morse
 */
public class A182622 extends LambdaSequence {

  /** Construct the sequence. */
  public A182622() {
    super(1, n -> {
      Z res = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisorsSorted()) {
        res = res.shiftLeft(d.bitLength()).add(d);
      }
      return res;
    });
  }
}
