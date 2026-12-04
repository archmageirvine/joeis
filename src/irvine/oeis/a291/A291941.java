package irvine.oeis.a291;

import irvine.oeis.CarlitzCompositionSequence;
import irvine.oeis.CarlitzCompositionSequence.Mode;
import irvine.oeis.CarlitzCompositionSequence.PartSet;

/**
 * A291941 Number of Carlitz compositions of n that either have length 1, or have length greater than or equal to 2 and are palindromic if we exclude the first part.
 * and are palindromic if we exclude the first part.
 * @author Gregory Morse
 */
public class A291941 extends CarlitzCompositionSequence {

  /** Construct the sequence. */
  public A291941() {
    super(1, Mode.TYPE_II, PartSet.ALL);
  }
}
