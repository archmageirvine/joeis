package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.a091.A091732;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A340089 a(n) = (n-1) / gcd(n-1, A091732(n)), where A091732 is an infinitary analog of Euler's phi function.
 * @author Gregory Morse
 */
public class A340089 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A340089() {
    super(1, new A091732(), (n, k) -> Z.valueOf(n - 1L).divide(k.gcd(n - 1L)));
  }
}
