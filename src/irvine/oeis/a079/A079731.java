package irvine.oeis.a079;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A079731 Fundamental piano frequencies in Hertz rounded to nearest integer.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A079731 extends FiniteSequence {

  /** Construct the sequence. */
  public A079731() {
    // A0 is 55/2 Hz; double at each octave and round half up.
    super(0, FINITE, IntStream.rangeClosed(0, 7).map(k -> ((55 << k) + 1) / 2).toArray());
  }
}
