package irvine.oeis.a214;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A214437 Least numbers whose groups of 2,3,...,n digits taken from the left are divisible by 2,3,...,n.
 * @author Georg Fischer
 */
public class A214437 extends FiniteSequence {

  protected A214437(final Predicate<Z> accept) {
    super(1, FINITE, new Z[0]);
    List<Z> row = List.of(Z.ZERO);
    for (int k = 1; !row.isEmpty(); ++k) {
      final List<Z> next = new ArrayList<>();
      boolean found = false;
      for (final Z prefix : row) {
        final Z base = prefix.multiply(10);
        for (int d = k == 1 ? 1 : 0; d <= 9; ++d) {
          final Z n = base.add(d);
          if (n.mod(k) == 0) {
            next.add(n);
            if (!found && accept.test(n)) {
              add(n);
              found = true;
            }
          }
        }
      }
      row = next;
    }
  }

  /** Construct the sequence. */
  public A214437() {
    this(n -> true);
  }
}
