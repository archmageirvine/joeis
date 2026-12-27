package irvine.oeis.a308;

import java.util.HashMap;
import java.util.Map;
import java.util.function.LongToIntFunction;

import irvine.math.lattice.Lattices;
import irvine.oeis.Sequence;
import irvine.oeis.a059.A059252;
import irvine.oeis.a059.A059253;
import irvine.oeis.a344.A344230;

/**
 * A308562 Squares visited a knight moving on a board numbered by Hilbert's space-filling curve and moving to the lowest-numbered available unvisited square at each step.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A308562 extends A344230 {

  private static LongToIntFunction hilbert() {
    final Sequence x = new A059252();
    final Sequence y = new A059253();
    final Map<Long, Integer> labels = new HashMap<>();
    return p -> {
      while (!labels.containsKey(p)) {
        labels.put(Lattices.KNIGHT.toPoint(x.next().longValueExact(), y.next().longValueExact()), labels.size() + 1);
      }
      return labels.get(p);
    };
  }

  /** Construct the sequence. */
  public A308562() {
    super(hilbert());
  }
}
