package irvine.oeis.a361;

import irvine.oeis.a002.A002202;
import irvine.oeis.a091.A091050;

/**
 * A361788 Number of divisors of n that are totient values (A002202).
 * @author Gregory Morse
 */
public class A361788 extends A091050 {

  /** Construct the sequence. */
  public A361788() {
    super(new A002202(), true, false);
  }
}
