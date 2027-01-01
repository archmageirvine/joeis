package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a000.A000040;
import irvine.oeis.a081.A081411;

/**
 * A343585 a(n) = A081411(n) mod prime(n+1).
 * @author Gregory Morse
 */
public class A343585 extends Combiner {

  /** Construct the sequence. */
  public A343585() {
    super(1, new A081411(), new A000040().skip(1), Z::mod);
  }
}
