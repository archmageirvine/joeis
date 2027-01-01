package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A216059 Smallest number not in Collatz trajectory starting at n.
 * @author Gregory Morse
 */
public class A216059 extends CollatzStatistic {

  /** Construct the sequence. */
  public A216059() {
    super(orbit -> {
      Z k = Z.ONE;
      while (orbit.contains(k)) {
        k = k.add(1);
      }
      return k;
    });
  }
}
