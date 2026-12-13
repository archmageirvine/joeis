package irvine.oeis.a353;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A353855
 * @author Gregory Morse
 */
public class A353855 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A353855() {
    super(0, 0, p -> CompositionParts.rank(CompositionParts.condensed(p)));
  }
}
