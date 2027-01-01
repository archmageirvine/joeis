package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A276115 Numbers whose digits have a permutation that is a palindrome.
 * @author Gregory Morse
 */
public class A276115 extends FilterSequence {

  /** Construct the sequence. */
  public A276115() {
    super(1, new A000027(), n -> {
      if (n.compareTo(Z.TEN) < 0) {
        return true;
      }
      int mask = 0;
      boolean pair = false;
      for (final char c : n.toString().toCharArray()) {
        final int bit = 1 << (c - '0');
        pair |= c != '0' && (mask & bit) != 0;
        mask ^= bit;
      }
      return pair && Integer.bitCount(mask) <= 1;
    });
  }
}
