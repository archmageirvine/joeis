package irvine.oeis.a363;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.HexagonalSpiralPermutation;

/**
 * A363938 Lexicographically earliest sequence of numbers in a hexagonal spiral such that their neighbors have no common prime factor.
 * @author Gregory Morse
 */
public class A363938 extends HexagonalSpiralPermutation {

  protected A363938(final long least) {
    super(least);
  }

  /** Construct the sequence. */
  public A363938() {
    this(1);
  }

  @Override
  protected boolean allowed(final Z candidate, final ArrayList<Z> neighbors) {
    for (final Z n : neighbors) {
      if (!candidate.gcd(n).isOne()) {
        return false;
      }
    }
    return true;
  }
}
