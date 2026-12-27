package irvine.oeis.a330;

import java.util.function.Function;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.FiniteSequence;
import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.a001.A001597;

/**
 * A330938 Numbers that cannot be written as the sum of four proper powers. A proper power is an integer of the form a^b where a,b are integers greater than or equal to 2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A330938 extends FiniteSequence {

  /** Construct the sequence. */
  public A330938() {
    super(1, FINITE, new int[0]);
    final DirectSequence powers = DirectSequence.create(1, new A001597());
    final Function<Z, Z> term = k -> powers.a(k.add(2));
    final SumRepresentationSequence sums = new SumRepresentationSequence(1, term, term, term, term);
    // Pollack and Treviño proved that there are precisely 21 exceptions.
    int count = 0;
    for (int n = 1; count < 21; ++n) {
      if (sums.next().isZero()) {
        add(Z.valueOf(n));
        ++count;
      }
    }
  }
}
