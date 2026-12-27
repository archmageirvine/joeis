package irvine.oeis.a174;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A174995 Products of decimal digits.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A174995 extends FiniteSequence {

  /** Construct the sequence. */
  public A174995() {
    super(1, FINITE, new Z[0]);
    final BitSet products = new BitSet();
    for (int i = 0; i <= 9; ++i) {
      for (int j = 0; j <= i; ++j) {
        products.set(i * j);
      }
    }
    products.stream().forEach(k -> add(Z.valueOf(k)));
  }
}
