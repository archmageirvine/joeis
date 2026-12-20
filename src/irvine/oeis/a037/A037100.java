package irvine.oeis.a037;

import irvine.oeis.GreedyPairSequence;
import irvine.oeis.a005.A005843;

/**
 * A037100 Lexically first set of (even) numbers, beginning with 4, such that for any two different terms, a(i) + a(j) + 1 is prime.
 * @author Sean A. Irvine
 */
public class A037100 extends GreedyPairSequence {

  /** Construct the sequence. */
  public A037100() {
    super(1, new A005843().skip(2), (n, t) -> t.add(n).add(1).isProbablePrime());
  }
}
