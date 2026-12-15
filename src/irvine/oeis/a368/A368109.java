package irvine.oeis.a368;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A368109
 * @author Gregory Morse
 */
public class A368109 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A368109() {
    super(Family::choices);
  }
}
