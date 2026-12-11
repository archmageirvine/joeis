package irvine.oeis.a208;

import irvine.oeis.BalancedAlphabetWords;
import irvine.oeis.BalancedAlphabetWords.Mode;
import irvine.oeis.triangle.LambdaArray;

/**
 * A208673 Number of words A(n,k), either empty or beginning with the first letter of the k-ary alphabet, where each letter of the alphabet occurs n times and letters of neighboring word positions are equal or neighbors in the alphabet; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A208673 extends LambdaArray {

  /** Construct the sequence. */
  public A208673() {
    super(0, (n, k) -> BalancedAlphabetWords.count(n, k, Mode.PATH));
  }
}
