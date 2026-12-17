package irvine.oeis.a263;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A263194 4-digit numbers (with leading zeros supplied where necessary) in which the sum of the number consisting of the first two digits and the number consisting of the last two digits equals the number consisting of the middle two digits.
 * @author Georg Fischer
 */
public class A263194 extends FiniteSequence {

  /** Construct the sequence. */
  public A263194() {
    super(1, FINITE, IntStream.range(0, 10000).filter(n -> n / 100 + n % 100 == n / 10 % 100).toArray());
  }
}
