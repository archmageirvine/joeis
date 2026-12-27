package irvine.oeis.a358;

import irvine.oeis.a379.A379778;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A358649 Number of convergent n X n matrices over GF(2).
 * @author Gregory Morse
 */
public class A358649 extends RowSumSequence {

  /** Construct the sequence. */
  public A358649() {
    super(new A379778());
  }
}
