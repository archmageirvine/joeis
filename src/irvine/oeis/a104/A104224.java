package irvine.oeis.a104;

import irvine.oeis.Combiner;
import irvine.oeis.a003.A003617;
import irvine.oeis.a003.A003618;

/**
 * A104224 Sum of the smallest and the largest n-digit primes.
 * @author Gregory Morse
 */
public class A104224 extends Combiner {

  /** Construct the sequence. */
  public A104224() {
    super(1, new A003617(), new A003618(), ADD);
  }
}
