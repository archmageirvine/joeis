package irvine.oeis.a272;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A272635 Numbers that are not a sum or a difference of two Fibonacci numbers.
 * @author Gregory Morse
 */
public class A272635 extends FilterSequence {

  /** Construct the sequence. */
  public A272635() {
    super(1, new A000027(), n -> {
      for (int k = 0; ; ++k) {
        final Z a = Functions.FIBONACCI.z(k);
        if (a.compareTo(n) > 0) {
          // A difference F(i) - F(j) with i > j is at least F(i-2).
          return !Predicates.FIBONACCI.is(a.subtract(n)) && !Predicates.FIBONACCI.is(Functions.FIBONACCI.z(k + 1).subtract(n));
        }
        if (Predicates.FIBONACCI.is(n.subtract(a))) {
          return false;
        }
      }
    });
  }
}
