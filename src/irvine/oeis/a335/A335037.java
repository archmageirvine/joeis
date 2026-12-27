package irvine.oeis.a335;

import irvine.oeis.a007.A007602;
import irvine.oeis.a091.A091050;

/**
 * A335037 a(n) is the number of divisors of n that are themselves divisible by the product of their digits.
 * @author Gregory Morse
 */
public class A335037 extends A091050 {

  /** Construct the sequence. */
  public A335037() {
    super(new A007602(), true, false);
  }
}
