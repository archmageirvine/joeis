package irvine.oeis.a294;

import irvine.oeis.a091.A091050;
import irvine.oeis.a091.A091191;

/**
 * A294890 Number of divisors of n that are primitively abundant (A091191).
 * @author Gregory Morse
 */
public class A294890 extends A091050 {

  /** Construct the sequence. */
  public A294890() {
    super(new A091191(), true, false);
  }
}
