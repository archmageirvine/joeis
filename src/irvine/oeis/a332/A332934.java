package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A332934 Sum of round(d^(3/2)) where d runs through the divisors of n.
 * @author Gregory Morse
 */
public class A332934 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A332934() {
    super(1, Z.ZERO, Z::add, (n, d) -> d.pow(3).shiftLeft(2).sqrt().add(1).divide2());
  }
}
