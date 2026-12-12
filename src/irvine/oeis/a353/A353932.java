package irvine.oeis.a353;

import irvine.oeis.CompositionPartArray;
import irvine.oeis.CompositionParts;

/**
 * A353932
 * @author Gregory Morse
 */
public class A353932 extends CompositionPartArray {

  /** Construct the sequence. */
  public A353932() {
    super(1, p -> CompositionParts.runSums(p));
  }
}
