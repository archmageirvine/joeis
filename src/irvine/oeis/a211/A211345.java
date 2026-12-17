package irvine.oeis.a211;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a079.A079212;

/**
 * A211345 a(n) is the largest n-digit number whose last k digits are divisible by the k-th prime for k = 1..n.
 * @author Georg Fischer
 */
public class A211345 extends FiniteSequence {

  protected A211345(final Function<List<Z>, Z> statistic) {
    super(1, FINITE, new Z[0]);
    final A079212 seq = new A079212();
    final List<Z> row = new ArrayList<>();
    Z limit = Z.TEN;
    Z t;
    while ((t = seq.next()) != null) {
      if (t.compareTo(limit) >= 0) {
        add(statistic.apply(row));
        row.clear();
        limit = limit.multiply(10);
      }
      row.add(t);
    }
    add(statistic.apply(row));
  }

  /** Construct the sequence. */
  public A211345() {
    this(row -> row.get(row.size() - 1));
  }
}
