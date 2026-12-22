package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A402963 Sum of the greatest cubefull divisor of k that is a unitary divisor of n for integers k from 1 to n.
 * @author Gregory Morse
 */
public class A402963 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A402963() {
    super(1, (p, e) -> {
      final Z q = p.pow(e);
      return e >= 3 ? q.multiply2().subtract(1) : q;
    });
  }
}
