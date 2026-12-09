package irvine.oeis.a293;

import irvine.oeis.LookToTheLeftSequence;

/**
 * A293630 "Look to the left" sequence starting with (1, 2): when the sequence has n terms, extend it by appending a(n) copies of a(1..n-1).
 * a(n) copies of a(1..n-1).
 * @author Gregory Morse
 */
public class A293630 extends LookToTheLeftSequence {

  /** Construct the sequence. */
  public A293630() {
    super(2);
  }
}
