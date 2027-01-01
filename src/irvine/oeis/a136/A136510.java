package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A136510 Smallest k&gt;1 such that in binary representation n is contained in n^k.
 * @author Gregory Morse
 */
public class A136510 extends LambdaSequence {

  /** Construct the sequence. */
  public A136510() {
    super(1, n -> {
      final String s = Long.toBinaryString(n);
      Z t = Z.valueOf(n);
      long k = 1;
      do {
        t = t.multiply(n);
        ++k;
      } while (!t.toString(2).contains(s));
      return Z.valueOf(k);
    });
  }
}
