package irvine.oeis.a322;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A322546 Numbers k such that every integer partition of k contains a 1 or a prime power.
 * @author Georg Fischer, Gregory Morse
 */
public class A322546 extends FiniteSequence {

  A322546(final boolean squareFree) {
    super(1, FINITE, new Z[0]);
    // Once we have a run the length of the smallest allowed part, all larger sums follow.
    final int minimum = squareFree ? 12 : 6;
    final BitSet sums = new BitSet();
    int run = 0;
    for (int n = 1; run < minimum; ++n) {
      if (Functions.OMEGA.i(n) > 1 && (!squareFree || Functions.MOBIUS.i(n) == 0)) {
        sums.set(n);
      }
      for (int j = minimum; !sums.get(n) && j <= n / 2; ++j) {
        if (sums.get(j) && sums.get(n - j)) {
          sums.set(n);
        }
      }
      if (sums.get(n)) {
        ++run;
      } else {
        run = 0;
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A322546() {
    this(false);
  }
}
