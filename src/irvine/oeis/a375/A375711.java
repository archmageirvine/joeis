package irvine.oeis.a375;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a013.A013929;

/**
 * A375711 Numbers k such that A013929(k+1) - A013929(k) = 3. In other words, the k-th nonsquarefree number is 3 less than the next nonsquarefree number.
 * @author Gregory Morse
 */
public class A375711 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A375711() {
    super(1, 1, new DifferenceSequence(new A013929()), 3);
  }
}
