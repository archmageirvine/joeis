package irvine.oeis.a135;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A135282 Largest k such that 2^k appears in the trajectory of the Collatz 3x+1 sequence started at n.
 * @author Gregory Morse
 */
public class A135282 extends CollatzStatistic {

  /** Construct the sequence. */
  public A135282() {
    super(orbit -> {
      for (final Z x : orbit) {
        if (x.bitCount() == 1) {
          return Z.valueOf(x.getLowestSetBit());
        }
      }
      throw new IllegalStateException();
    });
  }
}
