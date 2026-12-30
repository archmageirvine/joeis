package irvine.oeis.a138;

import irvine.oeis.RecordPositionSequence;

/**
 * A138756 Indices of record values in A138753 (a "prime" variation of the Collatz (3n+1) problem).
 * @author Gregory Morse
 */
public class A138756 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A138756() {
    super(1, 1, new A138753());
  }
}
