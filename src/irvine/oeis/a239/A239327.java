package irvine.oeis.a239;

import irvine.oeis.CarlitzCompositionSequence;
import irvine.oeis.CarlitzCompositionSequence.Mode;
import irvine.oeis.CarlitzCompositionSequence.PartSet;

/**
 * A239327 Number of palindromic Carlitz compositions of n.
 * @author Gregory Morse
 */
public class A239327 extends CarlitzCompositionSequence {

  /** Construct the sequence. */
  public A239327() {
    super(0, Mode.PALINDROME, PartSet.ALL);
  }
}
