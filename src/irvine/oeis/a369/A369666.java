package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A369666 Numbers k &gt; 1 for which A276085(A003415(k)) == k (mod 4), where A003415 is the arithmetic derivative, and A276085 is the primorial base log-function.
 * @author Gregory Morse
 */
public class A369666 extends FilterSequence {

  /** Construct the sequence. */
  public A369666() {
    super(1, new A000027().skip(1), k -> {
      final Z d = Functions.ARD.z(k);
      // The primorial log is 1 at 2 and 2 modulo 4 at every odd prime.
      return Math.floorMod(2 * Functions.BIG_OMEGA.i(d) - Functions.VALUATION.i(d, Z.TWO), 4) == k.mod(4);
    });
  }
}
