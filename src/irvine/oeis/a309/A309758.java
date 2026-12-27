package irvine.oeis.a309;

import irvine.math.z.Z;
import irvine.oeis.ConsecutiveWindowSums;

/**
 * A309758 Numbers that are sums of consecutive powers of 3.
 * @author Gregory Morse
 */
public class A309758 extends ConsecutiveWindowSums {

  /** Construct the sequence. */
  public A309758() {
    super(n -> Z.valueOf(3).pow(Math.toIntExact(n)), 0, 1, 1);
  }
}
