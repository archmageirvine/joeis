package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A243983 Sum of twin divisors of n.
 * @author Gregory Morse
 */
public class A243983 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A243983() {
    super(1, Z.ZERO, Z::add, (n, d) ->
      (d.compareTo(Z.TWO) > 0 && n.mod(d.subtract(2)).isZero()) || n.mod(d.add(2)).isZero() ? d : Z.ZERO);
  }
}
