package irvine.oeis.a376;

import irvine.oeis.FilterSequence;

/**
 * A376472 Composite terms in A376471.
 * @author Gregory Morse
 */
public class A376472 extends FilterSequence {

  /** Construct the sequence. */
  public A376472() {
    super(1, new A376471(), COMPOSITE);
  }
}
