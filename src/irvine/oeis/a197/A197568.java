package irvine.oeis.a197;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000796;
import irvine.oeis.a001.A001622;

/**
 * A197568 Product of n-th digit of Pi and n-th digit of the Golden Ratio.
 * @author Gregory Morse
 */
public class A197568 extends Combiner {

  /** Construct the sequence. */
  public A197568() {
    super(0, new A000796(), new A001622(), MULTIPLY);
  }
}
