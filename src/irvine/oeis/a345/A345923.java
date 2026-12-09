package irvine.oeis.a345;

import irvine.oeis.AlternatingCompositionSequence;

/**
 * A345923 Numbers k such that the k-th composition in standard order (row k of A066099) has reverse-alternating sum -2.
 * @author Gregory Morse
 */
public class A345923 extends AlternatingCompositionSequence {

  /** Construct the sequence. */
  public A345923() {
    super(1, true, s -> s == -2);
  }
}
