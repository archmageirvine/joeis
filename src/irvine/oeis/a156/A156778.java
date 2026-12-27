package irvine.oeis.a156;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000027;
import irvine.oeis.a007.A007504;

/**
 * A156778 a(n) = n*A007504(n)/2 = n*(sum of first n primes)/2.
 * @author Gregory Morse
 */
public class A156778 extends Combiner {

  /** Construct the sequence. */
  public A156778() {
    super(0, new A000027().prepend(0), new A007504(), (n, t) -> n.multiply(t).divide2());
  }
}
