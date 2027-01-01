package irvine.oeis.a097;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000040;
import irvine.oeis.a018.A018252;

/**
 * A097455 a(n) = gcd(prime(n)+1, composite(n)).
 * @author Gregory Morse
 */
public class A097455 extends Combiner {

  /** Construct the sequence. */
  public A097455() {
    super(1, new A000040(), new A018252(), (p, c) -> p.add(1).gcd(c));
  }
}
