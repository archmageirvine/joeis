package irvine.oeis.a197;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000796;
import irvine.oeis.a001.A001622;

/**
 * A197566 Sum of the n-th digit of Pi and the n-th digit of the Golden Ratio.
 * @author Gregory Morse
 */
public class A197566 extends Combiner {

  /** Construct the sequence. */
  public A197566() {
    super(0, new A000796(), new A001622(), ADD);
  }
}
