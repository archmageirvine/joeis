package irvine.oeis.a260;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A260985 Numbers k such that A001222(k) - A001221(k) is an odd prime.
 * @author Gregory Morse
 */
public class A260985 extends FilterSequence {

  /** Construct the sequence. */
  public A260985() {
    super(1, new A000027(), n -> {
      final Z d = Functions.BIG_OMEGA.z(n).subtract(Functions.OMEGA.z(n));
      return d.isOdd() && d.isProbablePrime();
    });
  }
}
