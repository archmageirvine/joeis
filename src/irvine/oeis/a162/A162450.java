package irvine.oeis.a162;

import java.util.TreeMap;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A162450 Zeroless pandigital 9-digit numbers which are the concatenation of three squares.
 * @author Gregory Morse
 */
public class A162450 extends FiniteSequence {

  protected A162450(final boolean twice) {
    super(1, FINITE, new Z[0]);
    final TreeMap<Z, Integer> counts = new TreeMap<>();
    final A162554 seq = new A162554();
    Z first;
    while ((first = seq.next()) != null) {
      final String[] squares = {first.square().toString(), seq.next().square().toString(), seq.next().square().toString()};
      for (int i = 0; i < 3; ++i) {
        for (int j = 0; j < 3; ++j) {
          if (i != j) {
            counts.merge(new Z(squares[i] + squares[j] + squares[3 - i - j]), 1, Integer::sum);
          }
        }
      }
    }
    counts.forEach((t, count) -> {
      if (!twice || count == 2) {
        add(t);
      }
    });
  }

  /** Construct the sequence. */
  public A162450() {
    this(false);
  }
}
