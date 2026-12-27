package irvine.oeis.a221;

import java.util.ArrayDeque;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A221616 Permutation of the minimal 27 balls of a ball clock after a 12-hour period.
 * @author Georg Fischer, Gregory Morse
 */
public class A221616 extends FiniteSequence {

  /** Construct the sequence. */
  public A221616() {
    super(1, FINITE, new Z[0]);
    final ArrayDeque<Z> queue = new ArrayDeque<>();
    for (int k = 1; k <= 27; ++k) {
      queue.add(Z.valueOf(k));
    }
    final ArrayDeque<Z> minutes = new ArrayDeque<>();
    final ArrayDeque<Z> fives = new ArrayDeque<>();
    final ArrayDeque<Z> hours = new ArrayDeque<>();
    for (int k = 1; k <= 720; ++k) {
      final Z ball = queue.remove();
      if (k % 5 != 0) {
        minutes.push(ball);
      } else {
        queue.addAll(minutes);
        minutes.clear();
        if (k % 60 != 0) {
          fives.push(ball);
        } else {
          queue.addAll(fives);
          fives.clear();
          if (k < 720) {
            hours.push(ball);
          } else {
            queue.add(ball);
            queue.addAll(hours);
          }
        }
      }
    }
    for (final Z n : queue) {
      add(n);
    }
  }
}
