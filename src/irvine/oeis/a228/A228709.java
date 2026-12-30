package irvine.oeis.a228;

import irvine.oeis.ComplementSequence;
import irvine.oeis.a030.A030141;

/**
 * A228709 Numbers having in decimal representation at least one pair of consecutive digits with the same parity.
 * @author Gregory Morse
 */
public class A228709 extends ComplementSequence {

  /** Construct the sequence. */
  public A228709() {
    super(1, new A030141());
  }
}
