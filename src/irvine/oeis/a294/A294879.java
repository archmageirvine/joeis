package irvine.oeis.a294;

import irvine.oeis.a001.A001608;
import irvine.oeis.a091.A091050;

/**
 * A294879 Number of proper divisors of n that are in Perrin sequence, A001608.
 * @author Gregory Morse
 */
public class A294879 extends A091050 {

  /** Construct the sequence. */
  public A294879() {
    super(new A001608(), true, true);
  }
}
