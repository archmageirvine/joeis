package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A341944 Next larger integer with same number of runs in binary expansion as n.
 * @author Gregory Morse
 */
public class A341944 extends LambdaSequence {

  /** Construct the sequence. */
  public A341944() {
    super(1, n -> {
      final int runs = Long.bitCount(n ^ (n >>> 1));
      long k = n;
      do {
        ++k;
      } while (Long.bitCount(k ^ (k >>> 1)) != runs);
      return Z.valueOf(k);
    });
  }
}
