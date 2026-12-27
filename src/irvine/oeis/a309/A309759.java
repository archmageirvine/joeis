package irvine.oeis.a309;

import irvine.math.z.Z;
import irvine.oeis.ConsecutiveWindowSums;

/**
 * A309759 Numbers that are sums of consecutive powers of 4.
 * @author Gregory Morse
 */
public class A309759 extends ConsecutiveWindowSums {

  /** Construct the sequence. */
  public A309759() {
    super(n -> Z.valueOf(4).pow(Math.toIntExact(n)), 0, 1, 1);
  }
}
