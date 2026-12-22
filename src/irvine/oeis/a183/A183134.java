package irvine.oeis.a183;

import irvine.oeis.BlockInsertionWords;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A183134 Square array A(n,k) by antidiagonals. A(n,k) is the number of length 2n k-ary words (n,k&gt;=0), either empty or beginning with the first character of the alphabet, that can be built by repeatedly inserting doublets into the initially empty word.
 * @author Gregory Morse
 */
public class A183134 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A183134() {
    super(0, (n, k) -> BlockInsertionWords.startingWithFirst(n, k, 2));
  }
}
