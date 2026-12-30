package irvine.oeis.a191;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A191576 Numbers n such that number of divisors of n equals the number of 1's in Gray code for n.
 * @author Gregory Morse
 */
public class A191576 extends FilterSequence {

  /** Construct the sequence. */
  public A191576() {
    super(1, new A000027(), k -> Functions.SIGMA0.z(k).equals(Z.valueOf(Functions.GRAY_ENCODE.z(k).bitCount())));
  }
}
