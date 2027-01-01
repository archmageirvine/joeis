package irvine.oeis.a340;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A340157 Numbers m such that numbers m, m + 1, m + 2 and m + 3 have k, 2k, 3k and 4k divisors respectively.
 * @author Gregory Morse
 */
public class A340157 extends FilterSequence {

  /** Construct the sequence. */
  public A340157() {
    super(1, new A000027(), k -> {
      final Z d = Functions.TAU.z(k);
      return Functions.TAU.z(k.add(1)).equals(d.multiply2()) && Functions.TAU.z(k.add(2)).equals(d.multiply(3)) && Functions.TAU.z(k.add(3)).equals(d.multiply(4));
    });
  }
}
