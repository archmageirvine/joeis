package irvine.oeis.a289;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A289250 Primes p such that p + 4 is a semiprime.
 * @author Gregory Morse
 */
public class A289250 extends FilterSequence {

  /** Construct the sequence. */
  public A289250() {
    super(1, new A000040(), n -> Functions.BIG_OMEGA.z(n.add(4)).equals(Z.valueOf(2)));
  }
}
