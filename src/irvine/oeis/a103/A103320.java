package irvine.oeis.a103;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a001.A001462;

/**
 * A103320 Condensed Golomb sequence: digits according to Golomb's sequence, same digits concatenated.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A103320 extends FiniteSequence {

  /** Construct the sequence. */
  public A103320() {
    super(1, FINITE, new Z[0]);
    final A001462 golomb = new A001462();
    for (int k = 1; k <= 9; ++k) {
      add(new Z(Integer.toString(k).repeat(golomb.next().intValueExact())));
    }
  }
}
