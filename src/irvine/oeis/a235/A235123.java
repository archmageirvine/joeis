package irvine.oeis.a235;

import irvine.math.graph.MatulaTree;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import java.util.function.BiFunction;

/**
 * A235123 The rounded atom-bond connectivity (ABC) of the rooted tree with Matula-Goebel number n (n &gt;= 2).
 * @author Gregory Morse
 */
public class A235123 extends LambdaSequence {

  // The weight function returns the square of the edge contribution.
  private static Z index(final long n, final BiFunction<Long, Long, Q> weight) {
    final Q[] squares = new MatulaTree(n).nodes().skip(1)
      .map(v -> weight.apply((long) v.degree(), (long) v.parent().degree())).toArray(Q[]::new);
    Q rational = Q.ZERO;
    for (final Q q : squares) {
      if (q.isSquare()) {
        rational = rational.add(q.sqrt());
      }
    }
    // Bound each irrational square root between successive multiples
    // of 1/scale. Positive irrational radicals cannot sum to a rational tie.
    for (Z scale = Z.ONE; ; scale = scale.shiftLeft(8)) {
      Z sum = Z.ZERO;
      int errors = 0;
      for (final Q q : squares) {
        if (!q.isSquare()) {
          sum = sum.add(q.num().multiply(scale.square()).divide(q.den()).sqrt());
          ++errors;
        }
      }
      final Z lower = rational.add(new Q(sum, scale)).round();
      if (lower.equals(rational.add(new Q(sum.add(errors), scale)).round())) {
        return lower;
      }
    }
  }

  protected A235123(final int offset, final BiFunction<Long, Long, Q> weight) {
    super(offset, n -> index(n, weight));
  }

  /** Construct the sequence. */
  public A235123() {
    this(2, (x, y) -> new Q(x + y - 2, x * y));
  }
}
