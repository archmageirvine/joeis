package irvine.oeis;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A statistic on the Collatz trajectory from n through the first occurrence of 1.
 * @author Gregory Morse
 */
public class CollatzStatistic extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param statistic function of the trajectory
   */
  protected CollatzStatistic(final Function<List<Z>, Z> statistic) {
    super(1, n -> {
      final List<Z> orbit = new ArrayList<>();
      Z x = Z.valueOf(n);
      orbit.add(x);
      while (!x.equals(Z.ONE)) {
        x = Functions.COLLATZ.z(x);
        orbit.add(x);
      }
      return statistic.apply(orbit);
    });
  }
}
