package irvine.oeis.a355;

import irvine.oeis.Combiner;
import irvine.oeis.a351.A351871;

/**
 * A355914 a(n) = gcd(b(n-1),b(n)), where b(n) = A351871(n).
 * @author Gregory Morse
 */
public class A355914 extends Combiner {

  /** Construct the sequence. */
  public A355914() {
    super(2, new A351871(), new A351871().skip(1), GCD);
  }
}
