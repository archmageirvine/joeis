package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A402965 Sum of the greatest odd divisor of k that is a unitary divisor of n for integers k from 1 to n.
 * @author Gregory Morse
 */
public class A402965 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A402965() {
    super(1, (p, e) -> {
      final Z q = p.pow(e);
      return !Z.TWO.equals(p) ? q.multiply2().subtract(1) : q;
    });
  }
}
