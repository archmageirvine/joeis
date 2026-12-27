package irvine.oeis.a294;

import irvine.oeis.a091.A091050;
import irvine.oeis.a175.A175526;

/**
 * A294902 Number of proper divisors of n that are in A175526.
 * @author Gregory Morse
 */
public class A294902 extends A091050 {

  /** Construct the sequence. */
  public A294902() {
    super(new A175526(), true, true);
  }
}
