package irvine.oeis.a110;

import irvine.oeis.PartialProductSequence;
import irvine.oeis.a013.A013929;

/**
 * A110901 Product_{k=1..n} (A013929(k)), the product of the first n positive integers that are each divisible by at least one square &gt;= 4.
 * @author Gregory Morse
 */
public class A110901 extends PartialProductSequence {

  /** Construct the sequence. */
  public A110901() {
    super(1, new A013929());
  }
}
