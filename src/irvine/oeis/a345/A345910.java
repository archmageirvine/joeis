package irvine.oeis.a345;

import irvine.oeis.AlternatingCompositionSequence;

/**
 * A345910 Numbers k such that the k-th composition in standard order (row k of A066099) has alternating sum -1.
 * @author Gregory Morse
 */
public class A345910 extends AlternatingCompositionSequence {

  /** Construct the sequence. */
  public A345910() {
    super(1, false, s -> s == -1);
  }
}
