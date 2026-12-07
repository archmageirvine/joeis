package irvine.oeis.a236;

import irvine.oeis.CompositionPartProfile;
import irvine.oeis.LambdaSequence;

/**
 * A236625 Total number of parts in all overcompositions of n.
 * @author Gregory Morse
 */
public class A236625 extends LambdaSequence {

  /** Construct the sequence. */
  public A236625() {
    super(0, CompositionPartProfile.overcompositions(true));
  }
}
