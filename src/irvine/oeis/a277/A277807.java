package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A277807 Numbers n such that A048720(n, A065621(n)) is a perfect square, but n is not in A023758.
 * @author Gregory Morse
 */
public class A277807 extends FilterSequence {

  private static boolean accept(final Z n) {
    final Z odd = n.shiftRight(n.getLowestSetBit());
    return odd.bitCount() != odd.bitLength() && A277699.product(odd).isSquare();
  }

  /** Construct the sequence. */
  public A277807() {
    super(1, new A000027(), A277807::accept);
  }
}
