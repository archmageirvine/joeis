package irvine.oeis.a341;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A341763 Numbers whose trajectory under iteration of sum of cubes of digits (map) produce a narcissistic number greater than nine.
 * @author Gregory Morse
 */
public class A341763 extends FilterSequence {

  /** Construct the sequence. */
  public A341763() {
    super(1, new A000027(), n -> {
      final Set<Z> seen = new HashSet<>();
      Z k = n;
      while (seen.add(k)) {
        final Z next = Functions.DIGIT_SUM_CUBES.z(k);
        if (next.equals(k)) {
          return k.compareTo(9) > 0;
        }
        k = next;
      }
      return false;
    });
  }
}
