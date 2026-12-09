package irvine.oeis.a345;

import irvine.oeis.AlternatingCompositionSequence;

/**
 * A345925 Numbers k such that the k-th composition in standard order (row k of A066099) has alternating sum 2.
 * @author Gregory Morse
 */
public class A345925 extends AlternatingCompositionSequence {

  /** Construct the sequence. */
  public A345925() {
    super(1, false, s -> s == 2);
  }
}
