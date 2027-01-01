package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.cons.SquareRootPeriod;

/**
 * A308778 Central element(s) in the period of the continued fraction expansion of sqrt(n), or 0 if no such element exists, or -1 if n is a square.
 * @author Gregory Morse
 */
public class A308778 extends LambdaSequence {

  /** Construct the sequence. */
  public A308778() {
    super(0, n -> {
      final long[] period = SquareRootPeriod.terms(n).toArray();
      return period.length < 2 ? Z.valueOf(period.length - 1) : Z.valueOf(period[period.length / 2 - 1]);
    });
  }
}
