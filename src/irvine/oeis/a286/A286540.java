package irvine.oeis.a286;

import irvine.oeis.Combiner;
import irvine.oeis.a259.A259934;

/**
 * A286540 a(n) = gcd(A259934(n), A259934(n-1)) = A009191(A259934(n)).
 * @author Gregory Morse
 */
public class A286540 extends Combiner {

  /** Construct the sequence. */
  public A286540() {
    super(1, new A259934(), new A259934().skip(1), GCD);
  }
}
