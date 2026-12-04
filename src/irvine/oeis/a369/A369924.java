package irvine.oeis.a369;

import irvine.oeis.UniformMultisetWordSequence;
import irvine.oeis.UniformMultisetWordSequence.Layout;

/**
 * A369924 Number of uniform words of length n with adjacent elements unequal using an infinite alphabet up to permutations of the alphabet.
 * permutations of the alphabet.
 * @author Gregory Morse
 */
public class A369924 extends UniformMultisetWordSequence {

  /** Construct the sequence. */
  public A369924() {
    super(0, Layout.LENGTH, 0, false);
  }
}
