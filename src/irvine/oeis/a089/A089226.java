package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A089226 Smallest composite number with exactly n 1's in binary representation.
 * @author Gregory Morse
 */
public class A089226 extends LambdaSequence {

  /** Construct the sequence. */
  public A089226() {
    super(1, n -> {
      if (n == 1) {
        return Z.valueOf(4);
      }
      Z t = Z.ONE.shiftLeft(n).subtract(1);
      while (t.isProbablePrime()) {
        t = Functions.SWIZZLE.z(t);
      }
      return t;
    });
  }
}
