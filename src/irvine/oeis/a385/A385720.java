package irvine.oeis.a385;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A385720 Numbers k &gt;= 1 such that k/A000005(k) + (k+1)/A000005(k+1) is an integer.
 * @author Gregory Morse
 */
public class A385720 extends FilterSequence {

  /** Construct the sequence. */
  public A385720() {
    super(1, new A000027(), n -> {
      final Z d = Functions.SIGMA0.z(n);
      final Z e = Functions.SIGMA0.z(n.add(1));
      return n.multiply(e).add(n.add(1).multiply(d)).mod(d.multiply(e)).isZero();
    });
  }
}
