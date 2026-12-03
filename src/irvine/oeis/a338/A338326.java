package irvine.oeis.a338;

import irvine.oeis.a000.A000290;
import irvine.oeis.transform.IntervalCountSequence;

/**
 * A338326 The number of biquadratefree powerful numbers (A338325) between the consecutive squares n^2 and (n+1)^2.
 * @author Gregory Morse
 */
public class A338326 extends IntervalCountSequence {

  /** Construct the sequence. */
  public A338326() {
    super(1, new A000290().skip(1), new A338325(), false);
  }
}
