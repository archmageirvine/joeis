package irvine.oeis.a118;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000009;

/**
 * A118303 Even values of the PartitionsQ function A000009.
 * @author Gregory Morse
 */
public class A118303 extends FilterSequence {

  /** Construct the sequence. */
  public A118303() {
    super(1, new A000009(), n -> n.isEven());
  }
}
