package irvine.oeis.a231;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000796;
import irvine.oeis.a001.A001113;

/**
 * A231325 Larger of corresponding digits of Pi and e.
 * @author Gregory Morse
 */
public class A231325 extends Combiner {

  /** Construct the sequence. */
  public A231325() {
    super(1, new A000796(), new A001113(), (x, y) -> x.max(y));
  }
}
