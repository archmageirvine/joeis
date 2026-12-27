package irvine.oeis.a359;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A359527 Nonnegative numbers k such that if 2^i and 2^j appear in the binary expansion of k, then 2^(i OR j) also appears in the binary expansion of k (where OR denotes the bitwise OR operator).
 * @author Gregory Morse
 */
public class A359527 extends FilterSequence {

  protected A359527(final boolean union) {
    super(1, new A001477(), n -> {
      for (int i = 0; i < n.bitLength(); ++i) {
        if (n.testBit(i)) {
          for (int j = 0; j < i; ++j) {
            if (n.testBit(j) && !n.testBit(union ? i | j : i & j)) {
              return false;
            }
          }
        }
      }
      return true;
    });
  }

  /** Construct the sequence. */
  public A359527() {
    this(true);
  }
}
