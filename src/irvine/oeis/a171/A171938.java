package irvine.oeis.a171;

import irvine.oeis.RecordSequence;
import irvine.oeis.a138.A138753;

/**
 * A171938 Record values in A138753 (a "prime" variation of the Collatz (3n+1) problem).
 * @author Gregory Morse
 */
public class A171938 extends RecordSequence {

  /** Construct the sequence. */
  public A171938() {
    super(1, new A138753(), false);
  }
}
