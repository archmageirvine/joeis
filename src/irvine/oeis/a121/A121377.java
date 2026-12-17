package irvine.oeis.a121;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A121377 ASCII codes for decimal digits.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A121377 extends FiniteSequence {

  /** Construct the sequence. */
  public A121377() {
    super(1, FINITE, IntStream.rangeClosed('0', '9').toArray());
  }
}
