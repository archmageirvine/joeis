package irvine.oeis.a357;

import irvine.oeis.DifferenceSequence;

/**
 * A357187 First differences A357186 = "Take the k-th composition in standard order for each part k of the n-th composition in standard order, then add up everything.".
 * @author Gregory Morse
 */
public class A357187 extends DifferenceSequence {

  /** Construct the sequence. */
  public A357187() {
    super(0, new A357186());
  }
}
