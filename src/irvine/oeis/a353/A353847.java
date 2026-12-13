package irvine.oeis.a353;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A353847
 * @author Gregory Morse
 */
public class A353847 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A353847() {
    super(0, 0, p -> CompositionParts.rank(CompositionParts.runSums(p)));
  }
}
