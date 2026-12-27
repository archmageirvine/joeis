package irvine.oeis.a217;

import irvine.oeis.InverseSequence;

/**
 * A217015 Permutation of natural numbers arising from applying the walk of a square spiral (e.g. A214526) to the data of rotated-square spiral (defined in A215468).
 * @author Gregory Morse
 */
public class A217015 extends InverseSequence {

  /** Construct the sequence. */
  public A217015() {
    super(1, new A217296());
  }
}
