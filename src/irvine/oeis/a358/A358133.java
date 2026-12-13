package irvine.oeis.a358;

import irvine.oeis.CompositionPartArray;
import irvine.oeis.CompositionParts;

/**
 * A358133
 * @author Gregory Morse
 */
public class A358133 extends CompositionPartArray {

  /** Construct the sequence. */
  public A358133() {
    super(3, p -> CompositionParts.differences(p, false));
  }
}
