package irvine.oeis.a374;

import irvine.oeis.CompositionPartArray;
import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionParts.RunType;

/**
 * A374629
 * @author Gregory Morse
 */
public class A374629 extends CompositionPartArray {

  /** Construct the sequence. */
  public A374629() {
    super(0, p -> CompositionParts.runLeaders(p, RunType.NONDECREASING));
  }
}
