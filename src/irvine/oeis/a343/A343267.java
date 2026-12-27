package irvine.oeis.a343;

import java.util.function.Function;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.FiniteSequence;
import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.a020.A020330;

/**
 * A343267 Numbers that are not the sum of four or fewer terms from A020330 (not necessarily distinct).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A343267 extends FiniteSequence {

  /** Construct the sequence. */
  public A343267() {
    super(1, FINITE, new int[0]);
    final DirectSequence blocks = DirectSequence.create(1, new A020330());
    final Function<Z, Z> term = k -> k.isZero() ? Z.ZERO : blocks.a(k);
    final SumRepresentationSequence sums = new SumRepresentationSequence(1, term, term, term, term);
    // Madhusudan et al. proved that there are precisely 56 exceptions.
    int count = 0;
    for (int n = 1; count < 56; ++n) {
      if (sums.next().isZero()) {
        add(Z.valueOf(n));
        ++count;
      }
    }
  }
}
