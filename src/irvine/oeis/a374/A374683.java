package irvine.oeis.a374;

import irvine.oeis.CompositionPartArray;
import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;

/**
 * A374683
 * @author Gregory Morse
 */
public class A374683 extends CompositionPartArray {

  /** Construct the sequence. */
  public A374683() {
    super(0, p -> CompositionParts.runLeaders(p, RunType.INCREASING));
  }
}
