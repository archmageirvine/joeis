package irvine.oeis.a183;

import irvine.oeis.BlockInsertionWords;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A183135 Square array A(n,k) by antidiagonals. A(n,k) is the number of length 2n k-ary words (n,k&gt;=0) that can be built by repeatedly inserting doublets into the initially empty word.
 * @author Gregory Morse
 */
public class A183135 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A183135() {
    super(0, (n, k) -> BlockInsertionWords.all(n, k, 2));
  }
}
