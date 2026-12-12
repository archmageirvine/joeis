package irvine.oeis.a389;

import irvine.oeis.CompositionPartArray;
import irvine.oeis.CompositionParts;

/**
 * A389733
 * @author Gregory Morse
 */
public class A389733 extends CompositionPartArray {

  /** Construct the sequence. */
  public A389733() {
    super(1, p -> CompositionParts.differences(p, true));
  }
}
