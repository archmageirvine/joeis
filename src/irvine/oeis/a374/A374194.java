package irvine.oeis.a374;

import irvine.oeis.a002.A002412;
import irvine.oeis.transform.LeastPairSumByMultiplicity;

/**
 * A374194 a(n) is the smallest number which can be represented as the sum of two nonzero hexagonal pyramidal numbers in exactly n ways, or -1 if no such number exists.
 * @author Georg Fischer
 */
public class A374194 extends LeastPairSumByMultiplicity {

  /** Construct the sequence. */
  public A374194() {
    super(new A002412(), 3);
  }
}
