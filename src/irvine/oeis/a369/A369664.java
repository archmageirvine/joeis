package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A369664 Numbers k of the form 4m+1, whose arithmetic derivative k' is of the form 4u+2, and k' has an odd number of prime factors.
 * @author Gregory Morse
 */
public class A369664 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A369664() {
    super(1, 1, 4, k -> {
      final Z d = Functions.ARD.z(k);
      return d.mod(4) == 2 && (Functions.BIG_OMEGA.l(d) & 1) == 1;
    });
  }
}
