package irvine.oeis.a354;

import irvine.oeis.FilterSequence;

/**
 * A354712 Nonprime numbers k such that the number of divisors of k divides k-1.
 * @author Gregory Morse
 */
public class A354712 extends FilterSequence {

  /** Construct the sequence. */
  public A354712() {
    super(1, new A354711(), NONPRIME);
  }
}
