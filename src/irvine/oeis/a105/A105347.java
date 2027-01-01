package irvine.oeis.a105;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a003.A003617;
import irvine.oeis.a003.A003618;

/**
 * A105347 Concatenation of the largest and the smallest n-digit primes (in that order).
 * @author Gregory Morse
 */
public class A105347 extends Combiner {

  /** Construct the sequence. */
  public A105347() {
    super(1, new A003617(), new A003618(), (a, b) -> new Z(b.toString() + a));
  }
}
