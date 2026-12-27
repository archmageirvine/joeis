package irvine.oeis.a072;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A072252 Numbers n for which one step of the Collatz iteration (3n+1)/2^r gives rise to values 41,35,29,23,17,11, and 5 for r=1,3,5,..,13.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A072252 extends FiniteSequence {

  static Z[] predecessors(final int start) {
    final Z[] res = new Z[(start + 1) / 6];
    for (int k = 0; k < res.length; ++k) {
      res[k] = Z.valueOf(start - 6L * k).shiftLeft(2 * k + 1).subtract(1).divide(3);
    }
    return res;
  }

  /** Construct the sequence. */
  public A072252() {
    super(1, FINITE, predecessors(41));
  }
}
