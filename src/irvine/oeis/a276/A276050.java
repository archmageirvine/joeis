package irvine.oeis.a276;

import irvine.oeis.FilterSequence;
import irvine.oeis.a274.A274849;

/**
 * A276050 Isolated deficient numbers that are composite.
 * @author Gregory Morse
 */
public class A276050 extends FilterSequence {

  /** Construct the sequence. */
  public A276050() {
    super(1, new A274849(), n -> !n.isProbablePrime());
  }
}
