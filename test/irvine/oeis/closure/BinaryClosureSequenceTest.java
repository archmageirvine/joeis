package irvine.oeis.closure;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import java.util.function.BinaryOperator;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class BinaryClosureSequenceTest extends TestCase {

  private void check(final BinaryOperator<Z> op, final boolean prime) {
    final BinaryClosureSequence seq = prime
      ? new BinaryClosureSequence(op, false, true, 1)
      : new BinaryClosureSequence(op, true, false, 3, 2, 2);
    final TreeSet<Z> pending = new TreeSet<>(prime ? List.of(Z.ONE) : List.of(Z.TWO, Z.THREE));
    final List<Z> terms = new ArrayList<>();
    for (int k = 0; k < 100; ++k) {
      final Z x = pending.pollFirst();
      assertEquals(x, seq.next());
      if (x == null) {
        return;
      }
      terms.add(x);
      for (final Z y : terms) {
        for (final Z n : new Z[] {op.apply(x, y), op.apply(y, x)}) {
          if (n.compareTo(x) > 0 && (!prime || n.isProbablePrime())) {
            pending.add(n);
          }
        }
      }
    }
  }

  public void testClosure() {
    check((x, y) -> x.square().add(y.square()).subtract(x.multiply(y)), false);
    check((x, y) -> x.square().subtract(y.square()), false);
    check((x, y) -> x.multiply(3).add(y.multiply2()), true);
  }
}
