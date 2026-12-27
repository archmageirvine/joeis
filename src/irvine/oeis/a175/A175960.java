package irvine.oeis.a175;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a001.A001191;

/**
 * A175960 First occurrences of decimal digits 0..9 in A001191 (Digits of squares).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A175960 extends FiniteSequence {

  /** Construct the sequence. */
  public A175960() {
    super(0, FINITE, new Z[0]);
    final A001191 seq = new A001191();
    final Z[] first = new Z[10];
    int missing = 10;
    for (long n = seq.getOffset(); missing != 0; ++n) {
      final int d = seq.next().intValue();
      if (first[d] == null) {
        first[d] = Z.valueOf(n);
        --missing;
      }
    }
    for (final Z n : first) {
      add(n);
    }
  }
}
