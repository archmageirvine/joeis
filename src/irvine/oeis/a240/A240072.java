package irvine.oeis.a240;

import irvine.math.z.Z;
import irvine.oeis.InverseSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.cons.SquareRootPeriod;

/**
 * A240072 Least number k with continued fraction of sqrt(k) having periodic part of length 2*n.
 * @author Gregory Morse
 */
public class A240072 extends InverseSequence {

  /** Construct the sequence. */
  public A240072() {
    super(1, 1, new LambdaSequence(1, n -> {
      final long length = SquareRootPeriod.terms(n).count();
      return Z.valueOf((length & 1) == 0 ? length / 2 : 0);
    }), 1);
  }
}
