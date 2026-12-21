package irvine.oeis.a246;

import irvine.oeis.a014.A014675;
import irvine.oeis.transform.LimitBlockSequence;

/**
 * A246128 Index sequence for limit-block extending the (2,1)-version of the infinite Fibonacci word A014675 with first term as initial block.
 * @author Gregory Morse
 */
public class A246128 extends LimitBlockSequence {

  /** Construct the sequence. */
  public A246128() {
    super(0, new A014675(), 0, 1, false, true);
  }
}
