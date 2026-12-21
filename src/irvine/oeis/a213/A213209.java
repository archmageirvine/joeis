package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A213209 Number of isolated even numbers in Collatz (3x+1) trajectory of n.
 * @author Gregory Morse
 */
public class A213209 extends CollatzStatistic {

  /** Construct the sequence. */
  public A213209() {
    super(orbit -> {
      long count = 0;
      int run = 0;
      for (final Z x : orbit) {
        if (x.isEven()) {
          ++run;
        } else {
          if (run == 1) {
            ++count;
          }
          run = 0;
        }
      }
      return Z.valueOf(count);
    });
  }
}
