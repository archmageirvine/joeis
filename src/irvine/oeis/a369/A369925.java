package irvine.oeis.a369;

import irvine.oeis.UniformMultisetWordSequence;
import irvine.oeis.UniformMultisetWordSequence.Layout;

/**
 * A369925 Number of uniform circular words of length n with adjacent elements unequal using an infinite alphabet up to permutations of the alphabet.
 * to permutations of the alphabet.
 * @author Gregory Morse
 */
public class A369925 extends UniformMultisetWordSequence {

  /** Construct the sequence. */
  public A369925() {
    super(0, Layout.LENGTH, 0, true);
  }
}
