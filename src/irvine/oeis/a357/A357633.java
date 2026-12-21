package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A357633 Half-alternating sum of the partition having Heinz number n.
 * @author Gregory Morse
 */
public class A357633 extends HeinzWords {

  protected A357633(final int shift) {
    super(p -> {
      long sum = 0;
      for (int k = 0; k < p.length; ++k) {
        sum += ((k + shift) & 2) == 0 ? p[k] : -p[k];
      }
      return Z.valueOf(sum);
    });
  }

  /** Construct the sequence. */
  public A357633() {
    this(0);
  }
}
