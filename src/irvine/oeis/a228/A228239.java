package irvine.oeis.a228;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000796;
import irvine.oeis.a001.A001113;

/**
 * A228239 Smaller of corresponding digits of Pi and e.
 * @author Gregory Morse
 */
public class A228239 extends Combiner {

  /** Construct the sequence. */
  public A228239() {
    super(1, new A000796(), new A001113(), MIN);
  }
}
