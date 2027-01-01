package irvine.oeis.a373;

import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A373658 a(n) = Sum_{k=0..n} binomial(n, k)*A050446(n, n - k). Alternating row sums of A373660.
 * @author Gregory Morse
 */
public class A373658 extends AlternatingRowSumSequence {

  /** Construct the sequence. */
  public A373658() {
    super(0, new A373660(), n -> n + 1);
  }
}
