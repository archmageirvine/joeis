package irvine.oeis.a345;

import irvine.oeis.AlternatingCompositionSequence;

/**
 * A345914 Numbers k such that the k-th composition in standard order (row k of A066099) has reverse-alternating sum &gt;= 0.
 * @author Gregory Morse
 */
public class A345914 extends AlternatingCompositionSequence {

  /** Construct the sequence. */
  public A345914() {
    super(1, true, s -> s >= 0);
  }
}
