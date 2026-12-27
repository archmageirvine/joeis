package irvine.oeis.a373;

import irvine.oeis.a003.A003624;
import irvine.oeis.a091.A091050;

/**
 * A373968 a(n) is the number of divisors of n that are Duffinian numbers (A003624).
 * @author Gregory Morse
 */
public class A373968 extends A091050 {

  /** Construct the sequence. */
  public A373968() {
    super(new A003624(), true, false);
  }
}
