package irvine.oeis.a183;

import irvine.oeis.a001.A001597;
import irvine.oeis.a091.A091050;

/**
 * A183096 a(n) = number of divisors of n that are not perfect powers.
 * @author Gregory Morse
 */
public class A183096 extends A091050 {

  /** Construct the sequence. */
  public A183096() {
    super(new A001597(), false, false);
  }
}
