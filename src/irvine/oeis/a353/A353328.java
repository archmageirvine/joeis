package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a000.A000012;
import irvine.oeis.a332.A332823;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A353328 Number of divisors d of n for which A332823(d) is positive (+1).
 * @author Gregory Morse
 */
public class A353328 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A353328() {
    super(new A000012(), 0, new SimpleTransformSequence(1, new A332823(), v -> v.signum() > 0 ? Z.ONE : Z.ZERO), 1);
  }
}
