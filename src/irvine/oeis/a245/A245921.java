package irvine.oeis.a245;

import irvine.oeis.a014.A014675;
import irvine.oeis.transform.LimitBlockSequence;

/**
 * A245921 Index sequence for limit-reversing the (2,1)-version of the infinite Fibonacci word A014675 with first term as initial block.
 * @author Gregory Morse
 */
public class A245921 extends LimitBlockSequence {

  /** Construct the sequence. */
  public A245921() {
    super(0, new A014675(), 0, 1, true, true);
  }
}
