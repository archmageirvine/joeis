package irvine.oeis.a293;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.a000.A000045;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A293675 a(n) is the least integer k such that k/Fibonacci(n) &gt; e.
 * @author Gregory Morse
 */
public class A293675 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A293675() {
    super(0, new A000045(), n -> n.isZero() ? Z.ZERO : CR.E.multiply(n).floor().add(1));
  }
}
