package irvine.oeis.a345;

import irvine.oeis.AlternatingCompositionSequence;

/**
 * A345911 Numbers k such that the k-th composition in standard order (row k of A066099) has reverse-alternating sum 1.
 * @author Gregory Morse
 */
public class A345911 extends AlternatingCompositionSequence {

  /** Construct the sequence. */
  public A345911() {
    super(1, true, s -> s == 1);
  }
}
