package irvine.oeis.a090;

import irvine.oeis.InverseSequence;

/**
 * A090424 Smallest number that can be written in binary representation as concatenation of other primes in exactly n ways.
 * @author Gregory Morse
 */
public class A090424 extends InverseSequence {

  /** Construct the sequence. */
  public A090424() {
    super(1, new A090418());
  }
}
