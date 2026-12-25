package irvine.oeis.a161;

import irvine.oeis.a000.A000142;
import irvine.oeis.transform.AeratedProductSequence;

/**
 * A161779 The sequence of factorials convolved with all its regularly "aerated" variants.
 * @author Gregory Morse
 */
public class A161779 extends AeratedProductSequence {
  /** Construct the sequence. */
  public A161779() {
    super(new A000142());
  }
}
