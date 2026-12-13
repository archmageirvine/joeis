package irvine.oeis.a357;

import irvine.oeis.CompositionPartArray;
import irvine.oeis.CompositionParts;

/**
 * A357135
 * @author Gregory Morse
 */
public class A357135 extends CompositionPartArray {

  /** Construct the sequence. */
  public A357135() {
    super(0, p -> CompositionParts.expandParts(p));
  }
}
