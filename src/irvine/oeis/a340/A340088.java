package irvine.oeis.a340;

import irvine.oeis.a091.A091732;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A340088 a(n) = A091732(n) / gcd(n-1, A091732(n)), where A091732 is an infinitary analog of Euler's phi function.
 * @author Gregory Morse
 */
public class A340088 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A340088() {
    super(1, new A091732(), (n, k) -> k.divide(k.gcd(n - 1L)));
  }
}
