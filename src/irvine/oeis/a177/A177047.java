package irvine.oeis.a177;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A177047 Least k&gt;1 such that n^k starts with n in base 2.
 * @author Gregory Morse
 */
public class A177047 extends LambdaSequence {

  /** Construct the sequence. */
  public A177047() {
    super(1, n -> {
      final String s = Long.toBinaryString(n);
      Z t = Z.valueOf(n);
      long k = 1;
      do {
        t = t.multiply(n);
        ++k;
      } while (!t.toString(2).startsWith(s));
      return Z.valueOf(k);
    });
  }
}
