package irvine.oeis.a401;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a342.A342001;

/**
 * A401724 a(n) = A276085(n) mod A342001(n), where A342001(n) = A003415(n)/A003557(n), and A276085 is fully additive with a(p) = p#/p.
 * @author Gregory Morse
 */
public class A401724 extends LambdaSequence {

  private static final DirectSequence DERIVATIVE = new A342001();

  /** Construct the sequence. */
  public A401724() {
    super(2, n -> {
      final Z d = DERIVATIVE.a(n);
      return d.isOne() ? Z.ZERO : Functions.PRIMORIAL_BASE_LOG.z(n).mod(d);
    });
  }
}
