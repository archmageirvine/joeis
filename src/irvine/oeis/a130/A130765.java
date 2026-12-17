package irvine.oeis.a130;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A130765 ASCII codes for lower case letters.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A130765 extends FiniteSequence {

  /** Construct the sequence. */
  public A130765() {
    super(1, FINITE, IntStream.rangeClosed('a', 'z').toArray());
  }
}
