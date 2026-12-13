package irvine.oeis.a333;

import irvine.oeis.CompositionPartArray;
import irvine.oeis.CompositionParts;

/**
 * A333769
 * @author Gregory Morse
 */
public class A333769 extends CompositionPartArray {

  /** Construct the sequence. */
  public A333769() {
    super(0, p -> CompositionParts.runLengths(p));
  }
}
