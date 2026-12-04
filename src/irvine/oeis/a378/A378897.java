package irvine.oeis.a378;

import irvine.oeis.a001.A001694;
import irvine.oeis.transform.SquarefreeGapSequence;

/**
 * A378897 Number of integers that are neither squarefree nor prime powers between consecutive powerful numbers, exclusive of powerful numbers themselves.
 * exclusive of powerful numbers themselves.
 * @author Gregory Morse
 */
public class A378897 extends SquarefreeGapSequence {

  /** Construct the sequence. */
  public A378897() {
    super(1, new A001694(), false);
  }
}
