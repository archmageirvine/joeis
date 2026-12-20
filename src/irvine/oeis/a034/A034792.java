package irvine.oeis.a034;

import irvine.math.z.Z;
import irvine.oeis.GreedyPairSequence;
import irvine.oeis.a000.A000217;

/**
 * A034792 Lexicographically earliest sequence of pairwise coprime triangular numbers.
 * @author Sean A. Irvine
 */
public class A034792 extends GreedyPairSequence {

  /** Construct the sequence. */
  public A034792() {
    super(1, new A000217().skip(1), (n, t) -> n.gcd(t).equals(Z.ONE));
  }
}
