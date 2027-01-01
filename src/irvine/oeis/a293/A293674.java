package irvine.oeis.a293;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.a000.A000045;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A293674 a(n) is the greatest integer k such that k/Fibonacci(n) &lt; e.
 * @author Gregory Morse
 */
public class A293674 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A293674() {
    super(0, new A000045(), n -> n.isZero() ? Z.ZERO : CR.E.multiply(n).floor());
  }
}
