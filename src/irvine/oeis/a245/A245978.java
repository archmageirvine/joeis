package irvine.oeis.a245;

import irvine.oeis.a014.A014675;
import irvine.oeis.transform.LimitBlockSequence;

/**
 * A245978 Index sequence for limit-reversing the infinite Fibonacci word A014675 = (s(0),s(1),...) = (2,1,2,2,1,2,1,2,...) using initial block (s(2),s(3)) = (2,2).
 * @author Gregory Morse
 */
public class A245978 extends LimitBlockSequence {

  /** Construct the sequence. */
  public A245978() {
    super(0, new A014675(), 2, 2, true, true);
  }
}
