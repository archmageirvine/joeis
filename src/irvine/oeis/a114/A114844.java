package irvine.oeis.a114;

import irvine.oeis.Combiner;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a000.A000796;
import irvine.oeis.a001.A001113;

/**
 * A114844 Sum of first n digits of Pi to digit-wise power of first n digits of e.
 * @author Gregory Morse
 */
public class A114844 extends PartialSumSequence {

  /** Construct the sequence. */
  public A114844() {
    super(1, new Combiner(new A000796(), new A001113(), Combiner.POW));
  }
}
