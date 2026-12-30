package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a025.A025487;

/**
 * A329897 Numbers k for which the 2-adic and 3-adic valuations of A025487(k) are equal, where A025487(k) is the k-th number which is a product of primorial numbers.
 * @author Gregory Morse
 */
public class A329897 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A329897() {
    super(1, 1, new A025487(), A329897::isEqual);
  }

  static boolean isEqual(final Z k) {
    return k.getLowestSetBit() == Functions.VALUATION.i(k, 3);
  }
}
