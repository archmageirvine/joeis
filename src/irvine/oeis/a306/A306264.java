package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.a324.A324388;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A306264 a(n) = 1 + d*a(n/d); a(1)=0. If n has only one prime divisor, then d=n, otherwise d is the greatest proper unitary divisor of n.
 * @author Gregory Morse
 */
public class A306264 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A306264() {
    super(1, new A324388(), (n, d) -> n == 1 ? Z.ZERO : d.equals(Z.valueOf(n)) ? Z.ONE : d.add(1));
  }
}
