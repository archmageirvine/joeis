package irvine.oeis.a358;

import irvine.oeis.CompositionPartArray;
import irvine.oeis.CompositionParts;

/**
 * A358134
 * @author Gregory Morse
 */
public class A358134 extends CompositionPartArray {

  /** Construct the sequence. */
  public A358134() {
    super(1, p -> CompositionParts.prefixSums(p));
  }
}
