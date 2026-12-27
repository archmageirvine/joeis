package irvine.oeis.a242;

import irvine.oeis.a005.A005117;
import irvine.oeis.recur.ConsecutiveSupportSums;

/**
 * A242667 Number of ways of representing n as the sum of one or more consecutive squarefree numbers.
 * @author Gregory Morse
 */
public class A242667 extends ConsecutiveSupportSums {

  /** Construct the sequence. */
  public A242667() {
    super(1, A005117::new);
  }
}
