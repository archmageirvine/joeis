package irvine.oeis.a238;

import irvine.math.z.Fibonacci;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A238736 Balancing Wieferich primes: primes p that divide their Pell quotients, where the Pell quotient of p is A000129(p - (2/p))/p and (2/p) is a Jacobi symbol.
 * @author Georg Fischer
 */
public class A238736 extends FilterSequence {

  /** Construct the sequence. */
  public A238736() {
    super(1, new A000040().skip(1), p -> Fibonacci.pell(p.subtract(Z.TWO.jacobi(p)), p.square()).isZero());
  }
}
