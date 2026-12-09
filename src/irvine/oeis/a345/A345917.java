package irvine.oeis.a345;

import irvine.oeis.AlternatingCompositionSequence;

/**
 * A345917 Numbers k such that the k-th composition in standard order (row k of A066099) has alternating sum &gt; 0.
 * @author Gregory Morse
 */
public class A345917 extends AlternatingCompositionSequence {

  /** Construct the sequence. */
  public A345917() {
    super(1, false, s -> s > 0);
  }
}
