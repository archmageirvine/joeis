package irvine.oeis.a327;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a326.A326622;

/**
 * A327906 Numbers with only one factorization into factors &gt; 1 with integer mean (namely, as a singleton).
 * @author Gregory Morse
 */
public class A327906 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A327906() {
    super(1, 1, new A326622(), 1);
  }
}
