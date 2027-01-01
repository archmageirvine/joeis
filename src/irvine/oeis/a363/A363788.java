package irvine.oeis.a363;

import irvine.oeis.FilterSequence;

/**
 * A363788 Even primitive binary Niven numbers: even terms of A363787.
 * @author Gregory Morse
 */
public class A363788 extends FilterSequence {

  /** Construct the sequence. */
  public A363788() {
    super(1, new A363787(), n -> n.isEven());
  }
}
