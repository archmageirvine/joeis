package irvine.oeis.a357;

import irvine.oeis.QToothpickWalkStatistics;

/**
 * A357434 a(n) is the number of distinct Q-toothpicks after the n-th stage of the structure described in A211000.
 * @author Gregory Morse
 */
public class A357434 extends QToothpickWalkStatistics {

  /** Construct the sequence. */
  public A357434() {
    super(Mode.ARCS);
  }
}
