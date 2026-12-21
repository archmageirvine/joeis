package irvine.oeis.a384;

import irvine.oeis.a000.A000027;
import irvine.oeis.base.BinaryIndexRows;

/**
 * A384877 Irregular triangle read by rows where row k lists the lengths of maximal anti-runs (increasing by more than 1) in the binary indices of n.
 * @author Gregory Morse
 */
public class A384877 extends BinaryIndexRows {

  /** Construct the sequence. */
  public A384877() {
    super(0, new A000027(), p -> lengths(p, false));
  }
}
