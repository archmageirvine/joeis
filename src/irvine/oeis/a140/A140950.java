package irvine.oeis.a140;

import irvine.oeis.Combiner;

/**
 * A140950 a(n) = A140944(n+1) - 3*A140944(n).
 * @author Gregory Morse
 */
public class A140950 extends Combiner {

  /** Construct the sequence. */
  public A140950() {
    super(0, new A140944().skip(1), new A140944(), (a, b) -> a.subtract(b.multiply(3)));
  }
}
