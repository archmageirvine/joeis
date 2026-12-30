package irvine.oeis.a361;

import java.util.List;

import irvine.oeis.a356.A356784;

/**
 * A361496 Inventory of positions as an irregular table; row 0 contains 0, subsequent rows contain the 0-based positions (mod 2) of 0's, followed by the positions (mod 2) of 1's in prior rows flattened.
 * @author Gregory Morse
 */
public class A361496 extends A356784 {

  @Override
  protected void append(final List<Integer> terms, final int value, final List<Integer> positions) {
    for (final int k : positions) {
      terms.add(k & 1);
    }
  }
}
