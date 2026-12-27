package irvine.oeis.a327;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A327762 a(n) = smallest positive number not already in the sequence such that all n(n+1)/2 numbers in the triangle of differences of the first n terms are distinct.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A327762 extends FiniteSequence {

  /** Construct the sequence. */
  public A327762() {
    super(1, FINITE, new int[0]);
    final Set<Z> seen = new HashSet<>();
    final List<Z> edge = new ArrayList<>();
    while (true) {
      // Appending x produces x minus each prefix sum of the old right edge.
      // Equal prefix sums make every extension impossible.
      Z sum = Z.ZERO;
      final Set<Z> offsets = new LinkedHashSet<>();
      offsets.add(sum);
      for (final Z d : edge) {
        sum = sum.add(d);
        if (!offsets.add(sum)) {
          return;
        }
      }
      Z x = Z.ONE;
      while (!valid(x, offsets, seen)) {
        x = x.add(1);
      }
      add(x);
      edge.clear();
      for (final Z offset : offsets) {
        edge.add(x.subtract(offset));
      }
      seen.addAll(edge);
    }
  }

  private static boolean valid(final Z x, final Set<Z> offsets, final Set<Z> seen) {
    for (final Z d : offsets) {
      if (seen.contains(x.subtract(d))) {
        return false;
      }
    }
    return true;
  }
}
