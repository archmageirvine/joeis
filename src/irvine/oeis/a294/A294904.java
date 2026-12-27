package irvine.oeis.a294;

import irvine.oeis.a091.A091050;
import irvine.oeis.a175.A175526;

/**
 * A294904 Number of divisors of n that are in A175526.
 * @author Gregory Morse
 */
public class A294904 extends A091050 {

  /** Construct the sequence. */
  public A294904() {
    super(new A175526(), true, false);
  }
}
