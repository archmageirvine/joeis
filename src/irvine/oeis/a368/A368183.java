package irvine.oeis.a368;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A368183
 * @author Gregory Morse
 */
public class A368183 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A368183() {
    super(Family::representativeSets);
  }
}
