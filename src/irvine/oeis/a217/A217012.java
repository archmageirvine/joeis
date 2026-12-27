package irvine.oeis.a217;

import irvine.oeis.InverseSequence;

/**
 * A217012 Permutation of natural numbers arising from applying the walk of a square spiral (e.g. A214526) to the data of right triangular type-3 spiral (defined in A214252).
 * @author Gregory Morse
 */
public class A217012 extends InverseSequence {

  /** Construct the sequence. */
  public A217012() {
    super(1, new A217293());
  }
}
