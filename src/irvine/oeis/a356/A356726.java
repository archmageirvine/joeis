package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.Roman;

/**
 * A356726 Integers which have in Roman numerals more distinct symbols than any smaller number.
 * @author Georg Fischer, Gregory Morse
 */
public class A356726 extends FiniteSequence {

  /** Construct the sequence. */
  public A356726() {
    super(1, FINITE, new Z[0]);
    long record = 0;
    for (int k = 1; k < 4000; ++k) {
      final long count = Roman.roman(k).chars().distinct().count();
      if (count > record) {
        add(Z.valueOf(k));
        record = count;
      }
    }
  }
}
