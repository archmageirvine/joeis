package irvine.oeis.a124;

import irvine.oeis.FilterSequence;

/**
 * A124983 Nonprime numbers == 1 (mod 4) with a unique partition as a sum of 2 squares x^2 + y^2.
 * @author Gregory Morse
 */
public class A124983 extends FilterSequence {

  /** Construct the sequence. */
  public A124983() {
    super(1, new A124982(), k -> k.mod(4) == 1);
  }
}
