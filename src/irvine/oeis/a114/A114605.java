package irvine.oeis.a114;

import irvine.oeis.Combiner;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a000.A000796;
import irvine.oeis.a001.A001113;

/**
 * A114605 Sum of first n digits of e to digit-wise power of first n digits of Pi.
 * @author Gregory Morse
 */
public class A114605 extends PartialSumSequence {

  /** Construct the sequence. */
  public A114605() {
    super(1, new Combiner(new A001113(), new A000796(), Combiner.POW));
  }
}
