package irvine.oeis.a390;

import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionPartArray;

/**
 * A390432
 * @author Gregory Morse
 */
public class A390432 extends CompositionPartArray {

  /** Construct the sequence. */
  public A390432() {
    super(3, CompositionFirstSums::firstSums);
  }
}
