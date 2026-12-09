package irvine.oeis.a322;

import irvine.oeis.LookToTheLeftSequence;

/**
 * A322425 Start with (1, 2, 3, 4, 5); if the sequence has n terms, extend it by appending a(n) copies of a(1..n-1): cf. "Look to the left" sequence A293630.
 * cf. "Look to the left" sequence A293630.
 * @author Gregory Morse
 */
public class A322425 extends LookToTheLeftSequence {

  /** Construct the sequence. */
  public A322425() {
    super(5);
  }
}
