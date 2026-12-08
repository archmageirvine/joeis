package irvine.oeis.a171;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a181.A181391;

/**
 * A171958 First differences of A181391.
 * @author Gregory Morse
 */
public class A171958 extends DifferenceSequence {

  /** Construct the sequence. */
  public A171958() {
    super(1, new A181391());
  }
}
