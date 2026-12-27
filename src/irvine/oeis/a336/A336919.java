package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a003.A003973;

/**
 * A336919 Numbers k such that A000005(k) does not divide A003973(k); numbers k for which A336839(k) &gt; 1.
 * @author Gregory Morse
 */
public class A336919 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A336919() {
    super(1, 1, new A003973(), (n, t) -> !t.mod(Functions.SIGMA0.z(n)).isZero());
  }
}
