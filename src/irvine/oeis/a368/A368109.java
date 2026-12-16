package irvine.oeis.a368;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A368109 Number of ways to choose a binary index of each binary index of n.
 * @author Gregory Morse
 */
public class A368109 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A368109() {
    super(Family::choices);
  }
}
