package irvine.oeis.a104;

import irvine.oeis.Combiner;
import irvine.oeis.a003.A003617;
import irvine.oeis.a003.A003618;

/**
 * A104226 Product of the smallest and largest n-digit primes.
 * @author Gregory Morse
 */
public class A104226 extends Combiner {

  /** Construct the sequence. */
  public A104226() {
    super(1, new A003617(), new A003618(), MULTIPLY);
  }
}
