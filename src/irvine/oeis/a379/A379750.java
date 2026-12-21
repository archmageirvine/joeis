package irvine.oeis.a379;

import irvine.oeis.FilterSequence;
import irvine.oeis.a023.A023200;

/**
 * A379750 First prime of cousin prime pairs which differ, in their binary representation, by a single bit.
 * @author Gregory Morse
 */
public class A379750 extends FilterSequence {

  /** Construct the sequence. */
  public A379750() {
    super(1, new A023200(), p -> !p.testBit(2));
  }
}
