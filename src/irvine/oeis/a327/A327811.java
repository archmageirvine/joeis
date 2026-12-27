package irvine.oeis.a327;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A327811 Numbers obtained from cyclically permuting the base-7 digits of 13143449029 and converting back to decimal.
 * @author Georg Fischer, Gregory Morse
 */
public class A327811 extends FiniteSequence {

  /** Construct the sequence. */
  public A327811() {
    super(1, FINITE, new Z[0]);
    final String s = Z.valueOf(13143449029L).toString(7);
    final TreeSet<Z> rotations = new TreeSet<>();
    for (int k = 0; k < s.length(); ++k) {
      rotations.add(new Z(s.substring(k) + s.substring(0, k), 7));
    }
    rotations.forEach(this::add);
  }
}
