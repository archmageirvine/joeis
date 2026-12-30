package irvine.oeis.a187;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000796;
import irvine.oeis.a001.A001113;

/**
 * A187747 (n-th digit of Pi) - (n-th digit of e).
 * @author Gregory Morse
 */
public class A187747 extends Combiner {

  /** Construct the sequence. */
  public A187747() {
    super(0, new A000796(), new A001113(), SUBTRACT);
  }
}
