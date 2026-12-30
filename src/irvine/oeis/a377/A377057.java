package irvine.oeis.a377;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000040;

/**
 * A377057 Numbers k such that there is at least one prime-power between prime(k)+1 and prime(k+1)-1.
 * @author Gregory Morse
 */
public class A377057 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A377057() {
    super(1, 1, new A000040(), p -> {
      final Z q = Functions.NEXT_PRIME.z(p);
      for (Z k = p.add(1); k.compareTo(q) < 0; k = k.add(1)) {
        if (Predicates.PRIME_POWER.is(k)) {
          return true;
        }
      }
      return false;
    });
  }
}
