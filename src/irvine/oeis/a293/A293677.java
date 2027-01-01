package irvine.oeis.a293;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.a000.A000045;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A293677 a(n) is the greatest integer k such that k/Fibonacci(n) &lt; Pi.
 * @author Gregory Morse
 */
public class A293677 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A293677() {
    super(0, new A000045(), n -> n.isZero() ? Z.ZERO : CR.PI.multiply(n).floor());
  }
}
