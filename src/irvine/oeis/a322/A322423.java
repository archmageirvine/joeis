package irvine.oeis.a322;

import irvine.oeis.LookToTheLeftSequence;

/**
 * A322423 Start with (1, 2, 3); when the sequence has n terms, extend it by appending a(n) copies of a(1..n-1). (Cf. "Look to the left" sequence A293630.).
 * (Cf. "Look to the left" sequence A293630.)
 * @author Gregory Morse
 */
public class A322423 extends LookToTheLeftSequence {

  /** Construct the sequence. */
  public A322423() {
    super(3);
  }
}
