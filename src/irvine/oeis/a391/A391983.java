package irvine.oeis.a391;

import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionPartArray;

/**
 * A391983
 * @author Gregory Morse
 */
public class A391983 extends CompositionPartArray {

  /** Construct the sequence. */
  public A391983() {
    super(1, p -> CompositionFirstSums.alternating(p, false, false));
  }
}
