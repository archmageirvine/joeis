package irvine.oeis.a103;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A103303 Complete list of digits used in the counting numbers (in base 10). Also known as the "Arabic numerals".
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A103303 extends FiniteSequence {

  /** Construct the sequence. */
  public A103303() {
    super(1, FINITE, IntStream.range(0, 10).toArray());
  }
}
