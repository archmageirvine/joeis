package irvine.oeis.a231;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A231879 Numbers k such that bigomega(k)^2 (cf. A001222) does not divide k.
 * @author Gregory Morse
 */
public class A231879 extends FilterSequence {

  /** Construct the sequence. */
  public A231879() {
    super(1, new A000027(), n -> n.isOne() || !n.mod(Functions.BIG_OMEGA.z(n).square()).isZero());
  }
}
