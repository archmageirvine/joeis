package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A369663 Numbers k of the form 4m+3, whose arithmetic derivative k' is of the form 4u+2, and k' has an even number of prime factors.
 * @author Gregory Morse
 */
public class A369663 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A369663() {
    super(1, 3, 4, k -> {
      final Z d = Functions.ARD.z(k);
      return d.mod(4) == 2 && (Functions.BIG_OMEGA.l(d) & 1) == 0;
    });
  }
}
