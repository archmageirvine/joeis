package irvine.oeis.a217;

import irvine.oeis.InverseSequence;

/**
 * A217014 Permutation of natural numbers arising from applying the walk of a square spiral (e.g. A214526) to the data of triangular horizontal-last spiral (defined in A214226).
 * @author Gregory Morse
 */
public class A217014 extends InverseSequence {

  /** Construct the sequence. */
  public A217014() {
    super(1, new A217295());
  }
}
