package irvine.oeis.a322;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A322901 Numbers whose prime indices are all powers of the same number.
 * @author Gregory Morse
 */
public class A322901 extends PrimeIndexPredicateSequence {

  static int base(final int v) {
    final Z b = Z.valueOf(v).isPower();
    return b == null ? v : b.intValueExact();
  }

  /** Construct the sequence. */
  public A322901() {
    super(true, p -> Arrays.stream(p).filter(v -> v != 1).map(A322901::base).distinct().count() <= 1);
  }
}
