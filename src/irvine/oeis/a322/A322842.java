package irvine.oeis.a322;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A322842 Primes p such that both p+2 and p-2 are neither prime nor semiprime.
 * @author Gregory Morse
 */
public class A322842 extends FilterSequence {

  /** Construct the sequence. */
  public A322842() {
    super(1, new A000040(), n ->
      (Functions.BIG_OMEGA.z(n.subtract(2)).compareTo(Z.valueOf(2)) > 0) && (Functions.BIG_OMEGA.z(n
        .add(2)).compareTo(Z.valueOf(2)) > 0));
  }
}
