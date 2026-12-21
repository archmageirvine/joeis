package irvine.oeis.a245;

import irvine.oeis.a014.A014675;
import irvine.oeis.transform.LimitBlockSequence;

/**
 * A245920 Limit-reverse of the (2,1)-version of the infinite Fibonacci word A014675 with first term as initial block.
 * @author Gregory Morse
 */
public class A245920 extends LimitBlockSequence {

  /** Construct the sequence. */
  public A245920() {
    super(0, new A014675(), 0, 1, true, false);
  }
}
