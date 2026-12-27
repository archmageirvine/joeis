package irvine.oeis.a216;

import java.util.HashSet;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a014.A014778;

/**
 * A216399 Numbers k such that the number of times digit 'm' used for writing the decimal representation of the numbers from 1 to k is equal to k for more than one value of m in the range m = 1 to 9.
 * @author Georg Fischer, Gregory Morse
 */
public class A216399 extends FiniteSequence {

  /** Construct the sequence. */
  public A216399() {
    super(1, FINITE, new Z[0]);
    final HashSet<Z> seen = new HashSet<>();
    final TreeSet<Z> repeated = new TreeSet<>();
    for (int digit = 1; digit < 10; ++digit) {
      for (final Z n : new A014778(digit).getInitTerms()) {
        if (!seen.add(n)) {
          repeated.add(n);
        }
      }
    }
    for (final Z n : repeated) {
      add(n);
    }
  }
}
