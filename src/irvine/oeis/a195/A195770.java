package irvine.oeis.a195;

import irvine.oeis.RationalPythagoreanTripleSequence;

/**
 * A195770 Positive integer a is repeated m times, where m is the number of 1-Pythagorean triples (a,b,c) satisfying a&lt;=b.
 *
 * Cf. the definition and list of related sequences in A195770.
 * @author Georg Fischer
 */
public class A195770 extends RationalPythagoreanTripleSequence {

  /** Construct the sequence. */
  public A195770() {
    this(0, 1, 1, false);
  }

  /**
   * Construct the selected coordinate sequence for the given coefficient.
   * @param leg code for the coordinate: 0 = a, 1 = b, 2 = c
   * @param kNum numerator of k
   * @param kDen positive denominator of k
   * @param primitive count only primitive triples
   */
  public A195770(final int leg, final int kNum, final int kDen, final boolean primitive) {
    super(leg, kNum, kDen, primitive);
  }
}
