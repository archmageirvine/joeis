package irvine.oeis.a104;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.a000.A000796;
import irvine.oeis.a001.A001113;

/**
 * A104691 Decimal expansions of e and Pi interlaced.
 * @author Gregory Morse
 */
public class A104691 extends InterleaveSequence {

  /** Construct the sequence. */
  public A104691() {
    super(1, new A001113(), new A000796());
  }
}
