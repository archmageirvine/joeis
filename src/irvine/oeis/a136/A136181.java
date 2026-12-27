package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A136181 Irregular array read by rows: row n contains the LCMs of each pair of consecutive positive divisors of n.
 * @author Gregory Morse
 */
public class A136181 extends DivisorRows {

  /** Construct the sequence. */
  public A136181() {
    super(2, 2, n -> adjacent(divisors(n), Z::lcm));
  }
}
