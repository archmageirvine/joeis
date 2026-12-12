package irvine.oeis.a209;

import irvine.oeis.BalancedAlphabetWords;
import irvine.oeis.BalancedAlphabetWords.Mode;
import irvine.oeis.triangle.LambdaArray;

/**
 * A209349 Number A(n,k) of initially rising meander words, where each letter of the cyclic k-ary alphabet occurs n times; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A209349 extends LambdaArray {

  /** Construct the sequence. */
  public A209349() {
    super(0, (n, k) -> BalancedAlphabetWords.count(n, k, Mode.RISING));
  }
}
