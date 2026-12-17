package irvine.oeis.a214;

import java.util.stream.IntStream;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A214832 Integer part of A440 piano key frequencies, start with A0 = the 1st key.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A214832 extends FiniteSequence {

  private static final Z A4 = Z.valueOf(440).pow(12);

  /** Construct the sequence. */
  public A214832() {
    // Key 49 is A4. Taking the integer twelfth root avoids rounding at exact octaves.
    super(1, FINITE, IntStream.rangeClosed(1, 88).mapToObj(k -> A4.shiftLeft(k - 49).root(12)).toArray(Z[]::new));
  }
}
