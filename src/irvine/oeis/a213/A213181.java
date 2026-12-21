package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A213181 Number of chains of even numbers of length 2 or more in the Collatz (3x+1) trajectory of n.
 * @author Gregory Morse
 */
public class A213181 extends CollatzStatistic {

  /** Construct the sequence. */
  public A213181() {
    super(orbit -> {
      long count = 0;
      int run = 0;
      for (final Z x : orbit) {
        if (x.isEven()) {
          ++run;
        } else {
          if (run >= 2) {
            ++count;
          }
          run = 0;
        }
      }
      return Z.valueOf(count);
    });
  }
}
