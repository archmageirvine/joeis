package irvine.oeis.a345;

import irvine.oeis.AlternatingCompositionSequence;

/**
 * A345920 Numbers k such that the k-th composition in standard order (row k of A066099) has reverse-alternating sum &lt; 0.
 * @author Gregory Morse
 */
public class A345920 extends AlternatingCompositionSequence {

  /** Construct the sequence. */
  public A345920() {
    super(1, true, s -> s < 0);
  }
}
