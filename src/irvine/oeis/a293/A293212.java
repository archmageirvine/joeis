package irvine.oeis.a293;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A293212 Binary XOR of the distinct prime divisors of n.
 * @author Gregory Morse
 */
public class A293212 extends LambdaSequence {

  /** Construct the sequence. */
  public A293212() {
    super(2, n -> {
      Z res = Z.ZERO;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        res = res.xor(p);
      }
      return res;
    });
  }
}
