package irvine.oeis.a236;

import irvine.oeis.CompositionPartProfile;
import irvine.oeis.LambdaSequence;

/**
 * A236002 Number of overcompositions of n.
 * @author Gregory Morse
 */
public class A236002 extends LambdaSequence {

  /** Construct the sequence. */
  public A236002() {
    super(0, CompositionPartProfile.overcompositions(false));
  }
}
