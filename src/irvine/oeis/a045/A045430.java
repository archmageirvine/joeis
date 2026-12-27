package irvine.oeis.a045;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A045430 Number of dominoes with n spots (in standard set).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A045430 extends FiniteSequence {

  /** Construct the sequence. */
  public A045430() {
    super(0, FINITE, IntStream.rangeClosed(0, 12).map(n -> Math.min(n, 12 - n) / 2 + 1).toArray());
  }
}
