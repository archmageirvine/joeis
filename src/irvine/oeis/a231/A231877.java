package irvine.oeis.a231;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A231877 Numbers k such that omega(k)^2 (cf. A001221) does not divide k.
 * @author Gregory Morse
 */
public class A231877 extends FilterSequence {

  /** Construct the sequence. */
  public A231877() {
    super(1, new A000027(), n -> n.isOne() || !n.mod(Functions.OMEGA.z(n).square()).isZero());
  }
}
