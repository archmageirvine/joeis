package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A350369 a(n) is the length of the longest sequence of consecutive tripling steps in the Collatz (3x+1) sequence beginning at n.
 * @author Gregory Morse
 */
public class A350369 extends CollatzStatistic {

  /** Construct the sequence. */
  public A350369() {
    super(orbit -> {
      int max = 0;
      int run = 0;
      for (final Z x : orbit) {
        if (x.isOdd() && !x.isOne()) {
          max = Math.max(max, ++run);
        } else if (x.getLowestSetBit() > 1) {
          run = 0;
        }
      }
      return Z.valueOf(max);
    });
  }
}
