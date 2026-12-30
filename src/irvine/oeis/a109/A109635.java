package irvine.oeis.a109;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000040;
import irvine.oeis.a000.A000796;

/**
 * A109635 Sum of prime(n) and n-th digit of Pi after the decimal point.
 * @author Gregory Morse
 */
public class A109635 extends Combiner {

  /** Construct the sequence. */
  public A109635() {
    super(1, new A000040(), new A000796().skip(), ADD);
  }
}
