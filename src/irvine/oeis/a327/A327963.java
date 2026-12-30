package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a048.A048103;

/**
 * A327963 If A327928(n) &gt; 0, a(n) = A276086(n), otherwise a(n) = A003415(n).
 * @author Gregory Morse
 */
public class A327963 extends LambdaSequence {

  private static final A048103 FREE = new A048103();

  /** Construct the sequence. */
  public A327963() {
    super(1, n -> {
      final Z d = Functions.ARD.z(n);
      return d.isZero() || FREE.is(d) ? d : Functions.PRIMORIAL_BASE_EXP.z(n);
    });
  }
}
