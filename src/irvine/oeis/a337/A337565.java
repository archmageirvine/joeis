package irvine.oeis.a337;

import irvine.oeis.CompositionPartArray;
import irvine.oeis.CompositionParts;

/**
 * A337565
 * @author Gregory Morse
 */
public class A337565 extends CompositionPartArray {

  /** Construct the sequence. */
  public A337565() {
    super(0, p -> CompositionParts.antiRunLengths(p));
  }
}
