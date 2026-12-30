package irvine.oeis.a241;

import irvine.oeis.ComplementSequence;
import irvine.oeis.a240.A240400;

/**
 * A241783 Numbers that cannot be partitioned into distinct parts of the form 3^k - 2^k, cf. A001047.
 * @author Gregory Morse
 */
public class A241783 extends ComplementSequence {

  /** Construct the sequence. */
  public A241783() {
    super(1, new A240400());
  }
}
