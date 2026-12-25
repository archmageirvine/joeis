package irvine.oeis.a300;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A300271 Smallest Heinz number of a partition obtained from y by removing one square from its Young diagram, where y is the integer partition with Heinz number n &gt; 1.
 * @author Gregory Morse
 */
public class A300271 extends HeinzWords {

  /** Construct the sequence. */
  public A300271() {
    super(2, p -> p.length == 0 ? new Z[0] : new Z[] {minimum(p)});
  }

  private static Z minimum(final int[] p) {
    Z n = Z.ONE;
    for (final int part : p) {
      n = n.multiply(Functions.PRIME.z(part));
    }
    Z min = n;
    for (int k = 0; k < p.length; ++k) {
      if (k + 1 == p.length || p[k] > p[k + 1]) {
        final Z reduced = n.divide(Functions.PRIME.z(p[k]));
        min = min.min(p[k] == 1 ? reduced : reduced.multiply(Functions.PRIME.z(p[k] - 1)));
      }
    }
    return min;
  }
}
