package irvine.oeis.a293;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.a000.A000045;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A293678 a(n) is the least integer k such that k/Fibonacci(n) &gt; Pi.
 * @author Gregory Morse
 */
public class A293678 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A293678() {
    super(0, new A000045(), n -> n.isZero() ? Z.ZERO : CR.PI.multiply(n).floor().add(1));
  }
}
