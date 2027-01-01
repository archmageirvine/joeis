package irvine.oeis.a091;

import irvine.math.z.PellConvergents;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000037;

/**
 * A091448 Numbers k such that a1 &gt; a2, where [a0,a1,a2,...] is the simple continued fraction of sqrt(k).
 * @author Gregory Morse
 */
public class A091448 extends FilterSequence {

  /** Construct the sequence. */
  public A091448() {
    super(1, new A000037(), v -> {
      final PellConvergents cf = new PellConvergents(v.longValueExact());
      cf.step();
      return cf.step() > cf.step();
    });
  }
}
