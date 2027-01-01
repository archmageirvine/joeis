package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A258324 Least common multiple of all n - d, where d &lt; n and d is a divisor of n.
 * @author Gregory Morse
 */
public class A258324 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A258324() {
    super(1, Z.ONE, Z::lcm, (n, d) -> n.equals(d) ? Z.ONE : n.subtract(d));
  }
}
