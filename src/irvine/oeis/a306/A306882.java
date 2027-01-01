package irvine.oeis.a306;

import irvine.math.z.InverseEuler;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005843;

/**
 * A306882 Even numbers k such that phi(m) = k^2 has no solution.
 * @author Gregory Morse
 */
public class A306882 extends FilterSequence {

  /** Construct the sequence. */
  public A306882() {
    super(1, new A005843().skip(1), n -> InverseEuler.inversePhi(n.square()).isEmpty());
  }
}
