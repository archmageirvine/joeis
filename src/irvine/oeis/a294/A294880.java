package irvine.oeis.a294;

import irvine.oeis.a001.A001608;
import irvine.oeis.a091.A091050;

/**
 * A294880 Number of divisors of n that are in Perrin sequence, A001608.
 * @author Gregory Morse
 */
public class A294880 extends A091050 {

  /** Construct the sequence. */
  public A294880() {
    super(new A001608(), true, false);
  }
}
