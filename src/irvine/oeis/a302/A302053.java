package irvine.oeis.a302;

import irvine.oeis.FilterPositionSequence;

/**
 * A302053 Squares (A000290) analog for nonstandard factorization process based on the sieve of Eratosthenes (A083221).
 * (A083221).
 * @author Gregory Morse
 */
public class A302053 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A302053() {
    super(0, 0, new A302052(), 1);
  }
}
