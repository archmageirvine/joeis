package irvine.oeis.a347;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A347453 Heinz numbers of odd-length integer partitions with integer alternating (or reverse-alternating) product.
 * @author Gregory Morse
 */
public class A347453 extends HeinzPartitionSequence {

  private static boolean integral(final int[] p) {
    long num = 1;
    long den = 1;
    for (int k = 0; k < p.length; ++k) {
      if ((k & 1) == 0) {
        num *= p[k];
      } else {
        den *= p[k];
      }
    }
    return num % den == 0;
  }

  /** Construct the sequence. */
  public A347453() {
    super(false, p -> (p.length & 1) == 1 && integral(p));
  }
}
