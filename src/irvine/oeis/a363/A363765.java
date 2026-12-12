package irvine.oeis.a363;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.HexagonalSpiralPermutation;

/**
 * A363765 Lexicographically earliest sequence of numbers in a hexagonal spiral such that their neighbors have no common digit.
 * @author Gregory Morse
 */
public class A363765 extends HexagonalSpiralPermutation {

  /** Construct the sequence. */
  public A363765() {
    super(0);
  }

  private int digits(final Z n) {
    int mask = 0;
    final String s = n.toString();
    for (int k = 0; k < s.length(); ++k) {
      mask |= 1 << (s.charAt(k) - '0');
    }
    return mask;
  }

  private int usedDigits(final ArrayList<Z> neighbors) {
    int mask = 0;
    for (final Z n : neighbors) {
      mask |= digits(n);
    }
    return mask;
  }

  @Override
  protected boolean allowed(final Z candidate, final ArrayList<Z> neighbors) {
    return (digits(candidate) & usedDigits(neighbors)) == 0;
  }

  @Override
  protected boolean positivePossible(final ArrayList<Z> neighbors) {
    // Any available nonzero digit can be repeated to make arbitrarily large labels.
    return (usedDigits(neighbors) & 0x3FE) != 0x3FE;
  }
}
