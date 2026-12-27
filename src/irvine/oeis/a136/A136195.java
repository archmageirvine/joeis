package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A136195 Irregular array read by rows: row n contains the sums of each pair of consecutive positive divisors of n.
 * @author Gregory Morse
 */
public class A136195 extends DivisorRows {

  /** Construct the sequence. */
  public A136195() {
    super(2, 2, n -> adjacent(divisors(n), Z::add));
  }
}
