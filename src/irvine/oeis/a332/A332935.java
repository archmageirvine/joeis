package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A332935 Sum of ceiling(n^(3/2)) where d runs through the divisors of n.
 * @author Gregory Morse
 */
public class A332935 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A332935() {
    super(1, Z.ZERO, Z::add, (n, d) -> d.pow(3).subtract(1).sqrt().add(1));
  }
}
