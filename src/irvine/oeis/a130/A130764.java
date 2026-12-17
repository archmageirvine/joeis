package irvine.oeis.a130;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A130764 ASCII codes for upper case letters.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A130764 extends FiniteSequence {

  /** Construct the sequence. */
  public A130764() {
    super(1, FINITE, IntStream.rangeClosed('A', 'Z').toArray());
  }
}
