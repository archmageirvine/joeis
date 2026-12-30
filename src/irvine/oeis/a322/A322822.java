package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.a052.A052331;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A322822 Lexicographically earliest such sequence a that a(i) = a(j) =&gt; f(i) = f(j) for all i, j, where f(2) = -1, f(n) = 0 if n is a Fermi-Dirac prime (A050376) &gt; 2, and f(n) = A300840(n) for all other numbers.
 * @author Gregory Morse
 */
public class A322822 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A322822() {
    // The Fermi-Dirac encoding is injective, so the shifted code suffices as a key.
    super(1, new SimpleTransformSequence(1, new A052331(), (n, x) -> n == 2 ? Z.NEG_ONE : x.bitCount() == 1 ? Z.ZERO : x.divide2().add(1)));
  }
}
