package irvine.oeis.a381;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a382.A382510;

/**
 * A381619 Sorted list of sums of 3 prices in minor currency units for a currency that has a 2-decimal minor unit, such that the riddle "sum of prices equals product of prices" has a solution, with prices expressed as floating point numbers with 2 decimals.
 * @author Gregory Morse
 */
public class A381619 extends FiniteSequence {

  private static List<Z> values(final int n, final boolean counts) {
    final List<Z> res = new ArrayList<>();
    A382510.solutions(n, prices -> {
      if (counts) {
        final int index = Math.toIntExact(prices[0]) - 1;
        while (res.size() <= index) {
          res.add(Z.ZERO);
        }
        res.set(index, res.get(index).add(1));
      } else {
        res.add(Z.valueOf(Arrays.stream(prices).sum()));
      }
    });
    if (!counts) {
      Collections.sort(res);
    }
    return res;
  }

  protected A381619(final int n, final boolean counts) {
    super(1, FINITE, values(n, counts));
  }

  /** Construct the sequence. */
  public A381619() {
    this(3, false);
  }
}
