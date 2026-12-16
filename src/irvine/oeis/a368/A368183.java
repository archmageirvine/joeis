package irvine.oeis.a368;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A368183 Number of sets that can be obtained by choosing a different binary index of each binary index of n.
 * @author Gregory Morse
 */
public class A368183 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A368183() {
    super(Family::representativeSets);
  }
}
