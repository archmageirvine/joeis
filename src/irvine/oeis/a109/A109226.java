package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A109226 If g(x) is the x-th prime gap, then g(a(n)) are prime gaps which are greater than the sum of the preceding two prime gaps.
 * @author Gregory Morse
 */
public class A109226 extends FilterSequence {

  /** Construct the sequence. */
  public A109226() {
    super(1, new LambdaSequence(3, Z::valueOf), n ->
      Functions.PRIME.z(n.add(1)).subtract(Functions.PRIME.z(n)).compareTo(Functions.PRIME.z(n
        .subtract(1).add(1)).subtract(Functions.PRIME.z(n.subtract(1))).add(Functions.PRIME.z(n
        .subtract(2).add(1)).subtract(Functions.PRIME.z(n.subtract(2))))) > 0);
  }
}
