package irvine.oeis.a271;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A271080 Integers k such that s(k) = 7523267 + 11184810*k and s(k) + 14 are consecutive primes.
 * @author Gregory Morse
 */
public class A271080 extends FilterSequence {

  /** Construct the sequence. */
  public A271080() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.multiply(11184810).add(7523267).abs().isProbablePrime() && Functions.NEXT_PRIME.z(n
        .multiply(11184810).add(7523267)).equals(n.multiply(11184810).add(7523267).add(14)));
  }
}
