package irvine.oeis.a260;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A260872 Squarefree numbers k such that k+1 has no primes of the form 4*m-1 and at most one 2 in its prime factorization.
 * @author Gregory Morse
 */
public class A260872 extends FilterSequence {

  /** Construct the sequence. */
  public A260872() {
    super(1, new A005117(), n -> {
      if (n.mod(4) == 3) {
        return false;
      }
      for (final Z p : Jaguar.factor(n.add(1)).toZArray()) {
        if (p.mod(4) == 3) {
          return false;
        }
      }
      return true;
    });
  }
}
