package irvine.oeis.a261;

import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A261698 Irregular triangle read by rows in which row n lists the odd divisors of n in the order as follows: the smallest, the largest, the second smallest, the second largest, the third smallest, the third largest, and so on.
 * @author Gregory Morse
 */
public class A261698 extends DivisorRows {

  /** Construct the sequence. */
  public A261698() {
    super(1, 1, n -> alternate(filter(divisors(n), Z::isOdd)));
  }
}
